/*
 * Title: 签收件
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Highcharts = require('highcharts'),
		Cache = require("bizcommon").bizcache,
		Moment = require('moment'),
		DataSet = require('./signbill-ds');
	var ENI = require('common').ENI;
	
	var BizCommonUtils = require("bizcommon").bizutils;
	var Utils = require('common').utils;
	var user = Utils.getUser();
	var menuId = Utils.request('menuId');
	//创建Tab页
	Clui.createTabPanel();
	
	var	dsInvalidSigner = DataSet.dsInvalidSigner,
		dsSignExplanation = DataSet.dsSignExplanation,
		dsSignBill = DataSet.dsSignBill,
		dsOrderNos = DataSet.dsOrderNos,
		dsSignBillTemplate = DataSet.dsSignBillTemplate;
	
	var dsImportTemplate,
		dsImportedData,
		mainBoMeta;
	var skipFireQuery = false;

	
	// 库位平面图头部的货物信息
	dsSignBill.queryUrl('/cl-restapi/signbill/find.do');
	dsSignBill.submitUrl("/cl-restapi/signbill/save.do");
	
	// 查询订单编号(未签收)
	dsOrderNos.queryUrl('/cl-restapi/signbill/ordernos/find.do');
	
	//用户数据，用作过滤条件
	var tenantId = user.tenantId;
	var branchCode = user.branchCode;
	var userId = user.userCode;
	//数据集只读
	dsSignBill.readOnly(true);
	
	//事件组
	var events = {
		addSign: function(){
			dsSignBill.readOnly(false);
			//按钮控制
			$('#btnImgSign').attr('disabled',true);
			$('#pickfiles').attr('disabled',true);
			
			// 签收件集合数据
			var signData = dsSignBill.dataList();
			// 1. 如果签收集合为空，就直接新增一条
			if(!signData || signData.length ===0){
				dsSignBill.appendRecord();
				dsSignBill.focusEditControl('orderNo');
				dsSignBill.setFieldValue('createDate', new Date(), 0);
				dsSignBill.setFieldValue('siteCode', branchCode);
				dsSignBill.setFieldValue('staffCode', userId);
				
				// 2. 如果签收集合有数据，就判断当前填写的数据是否正确，只有数据正确以后才能新增吓一条数据
			}else if(dsSignBill.confirm()){ 
				var orderNo = dsSignBill.getFieldValue('orderNo');
				var orderNos = [];
				orderNos.push(orderNo);
				// 1. 检查订单号是否正确
				dsOrderNos.query({'orderNos': orderNos, unsigned: 'unsigned'}).done(function(result){
					//a. 查询订单是不是已经签收过
					var errorMessageStr = '';
					if(result && result.extraInfo){
						if(result.extraInfo.orderNos && result.extraInfo.orderNos.length > 0){
							// b.查询签收表中的订单号
							var findOrderNosData = result.extraInfo.orderNos;
							errorMessageStr +='订单号：' + findOrderNosData.toString() + '已经签收,不能重复签收。';
						}
						if(result.extraInfo.canceledOrderNos && result.extraInfo.canceledOrderNos.length > 0){
							// c.已经取消的订单号
							var canceledOrderNos = result.extraInfo.canceledOrderNos;
							errorMessageStr +='订单号：'+ canceledOrderNos.toString() + '已经取消，不能签收。';
						}
					}
					// 如果错误信息不为空就提示
					if(errorMessageStr !== ''){
						// c. 如果订单已签收，就提示用户。
						Clui.alert(errorMessageStr);
					}else{
						// 2. 检查收件人是否正确
						var signName = dsSignBill.getFieldValue('signName');
						var orderNo = dsSignBill.getFieldValue('orderNo');
						// 3. 查看该订单号有没有重复
						var findDataByOrderNo = dsSignBill.dataList().filter(function(item){
							return item.orderNo === orderNo;
						})
						// 4. 收件人名称不正确就提示用户
						if(!signName || signName.trim() === ''){
							Clui.show('签收人不能为空');
						}else if(findSigner(signName)){
							Clui.show('签收人：' + '"' + signName + '"' + '。不规范，请填写正确的收件人姓名。');
						// 5. 订单号重复就提示用户
						}else if(findDataByOrderNo && findDataByOrderNo.length > 1){
							Clui.show('订单号：' + orderNo + "已经出现在列表中，不能重复添加。");
						}else{
							dsSignBill.appendRecord();
							dsSignBill.focusEditControl('orderNo');
							dsSignBill.setFieldValue('createDate', new Date(), 0);
							dsSignBill.setFieldValue('siteCode', branchCode);
							dsSignBill.setFieldValue('staffCode', userId);
						}
					}
				});
			}
		},
		deleteSign: function(){
			if(dsSignBill.selectedRecords()){
				dsSignBill.deleteRecord();
				dsSignBill.readOnly(true);
			}
			var dataList = dsSignBill.dataList();
			if(!dataList || dataList.length ===0){
				//按钮控制
				$('#btnAddSign').attr('disabled',false);
				$('#pickfiles').attr('disabled',false);
				$('#btnImgSign').attr('disabled',false);
			}
		},
		imgSign: function(){
			signImgDialog.show();
		},
		download: function(){
			var fileName = '签收导入模板.xlsx', data = dsSignBillTemplate.exportCsv(true, true);
			ENI.exports(data, fileName);
		},
		save: function(){
			if(dsSignBill && dsSignBill.confirm() && dsSignBill.dataList()){
				$('body').showLoading('正在保存数据。');
				var signData = dsSignBill.dataList();
				// 1. 检查数据正确性
				var isRight = checkSignBillData(signData);
				
				// 2. 有错误信息,页面表格显示错误信息
				var fieldRow = dsSignBill.getField('errorMessage');//得到列对象
				fieldRow.visible(!isRight);//显示或隐藏列
				jslet('#signTabDiv').renderAll();//刷新表格 
				dsSignBill.refreshControl();
				if(!isRight){
					Clui.show('有错误信息，请检查并修改后再保存。');
					$('body').hideLoading();
					return false;
				}
				
				//3. 判断订单编号是否正确，订单已经签收过也不允许重复签收
				dsOrderNos.query({'orderNos': noRepeatOrderNoArray, unsigned: 'unsigned'}).done(function(result){
					//a. 查询订单是不是已经签收过
					if(result && result.extraInfo){
						var errorMessageStr = '';
						if(result.extraInfo.orderNos && result.extraInfo.orderNos.length > 0){
							// b.查询签收表中的订单号
							var findOrderNosData = result.extraInfo.orderNos;
							errorMessageStr +='订单号：' + findOrderNosData.toString() + '已经签收,不能重复签收。';
						}
						if(result.extraInfo.canceledOrderNos && result.extraInfo.canceledOrderNos.length > 0){
							// c.已经取消的订单号
							var canceledOrderNos = result.extraInfo.canceledOrderNos;
							errorMessageStr +='订单号：'+ canceledOrderNos.toString() + '已经取消，不能签收。';
						}
						if(errorMessageStr !== ''){
							// c. 如果订单已签收，就提示用户。
							Clui.alert(errorMessageStr);
							$('body').hideLoading();
							return false;
						}
					}
					
					//4. 如果数据正确，就执行保存操作
					dsSignBill.selectAll(true);
					dsSignBill.submitSelected('../../../cl-restapi/signbill/save.do').done(function(result){
						dsSignBill.dataList(null);
						dsSignBill.readOnly(true);
						//按钮控制
						$('#btnAddSign').attr('disabled',false);
						$('#pickfiles').attr('disabled',false);
						$('#btnImgSign').attr('disabled',false);
						$('body').hideLoading();
					});
				});
			}
		},
		//图片签收确认
		signImgConfirm: function(){
			if(!signImgArray || signImgArray.length <=0){
				Clui.show("请先选择图片");
			}else{
				var dateTime = new Date();
				for ( var i in signImgArray) {
					dsSignBill.appendRecord();
					dsSignBill.setFieldValue('orderNo', i);
					dsSignBill.setFieldValue('createDate', dateTime);
					dsSignBill.setFieldValue('photograph', signImgArray[i]);
					dsSignBill.setFieldValue('signName', '图片签收');
					dsSignBill.setFieldValue('siteCode', branchCode);
					dsSignBill.setFieldValue('staffCode', userId);
				}
				dsSignBill.readOnly(false);
				signImgDialog.close();
				signImgArray = {};
				$('#filelist1').html('');
				var dataList = dsSignBill.dataList();
				//如果表格中有数据，就做按钮流程控制
				if(dataList && dataList.length > 0){
					//按钮控制
					$('#pickfiles').attr('disabled',true);
					$('#btnImgSign').attr('disabled',true);
					$('#btnAddSign').attr('disabled',true);
				}
			}
		}
	};
	var actions =  [
	    {selector: '#btnAddSign', evt:'click', func:events.addSign, actionCode: 'edit'},
	    {selector: '#btnDelete', evt:'click', func:events.deleteSign, actionCode: 'edit'},
	    {selector: '#btnImgSign', evt:'click', func:events.imgSign, actionCode: 'query'},
		{selector: '#btnDownload', evt:'click', func:events.download, actionCode: 'query'},
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'edit'},
		{selector: '#btnsignImgConfirm', evt:'click', func:events.signImgConfirm, actionCode: 'edit'},
	];
	BizCommonUtils.createAction("d_scan_signbill", actions);
	
	/**
	 * 6. 保存前验证数据的正确性
	 * 
	 * @param signData
	 */
	var noRepeatOrderNoArray; // 不重复的订单编号数组
	function checkSignBillData(signData){
		noRepeatOrderNoArray = [];
		var isRight = true;
		var reg = /^[A-Za-z0-9-_./]+$/;// 订单规则
		var nowDateTime = new Date();// 当前时间
		var noRepeatOrderNo = {}; // 不重复的订单编号对象
		
		signData.forEach(function(item, index){
			// 清理缓存
			item._jl_.cache = {};
			// 初始化错误信息
			item.errorMessage = '';
			// a. 订单号格式正确性“/^[A-Za-z0-9-_./]+$/”
	        if(item.orderNo && !reg.test(item.orderNo)){
	        	item.errorMessage += '订单号不符合规则；';
	        	isRight = false;
	        }
			// b. 必填项不为空
			if(!item.orderNo || item.orderNo.toString().trim() === ''
				|| !item.signName || item.signName.toString().trim() === ''){
				item.errorMessage += '订单号和签收人不能为空；';
				isRight = false;
			}
			// c. 签收人是否规范，不能出现在关键词中
			if(item.signName && item.signName.toString().trim() !== ''
				&& invalidSignerData[item.signName]){
				item.errorMessage += '签收人不规范；';
				isRight = false;
			}
			
			// c. 签收说明正确性
			//			if(item.)
			// d. 订单是否重复
			if(item.orderNo && item.orderNo !== ''
				&& !noRepeatOrderNo[item.orderNo]){
				noRepeatOrderNo[item.orderNo] = item.orderNo;
				noRepeatOrderNoArray.push(item.orderNo);
			}else if(item.orderNo && item.orderNo !== ''
				&& noRepeatOrderNo[item.orderNo]){
				item.errorMessage += '订单号重复；';
				isRight = false;
			}
			// f. 订单时间
			var createDate = item.createDate;
			if(nowDateTime < createDate || (nowDateTime - createDate)/(1000*60*60*24) > 31){
				item.errorMessage += '签收时间不能大于当前系统时间，不能小于当前日期前30天；';
				isRight = false;
			}
		})
		return isRight;
	}
	
	// 3. 文件导入
	//创建文件上传框数据集（contentId 是HTML页面的一个div id='queUploadDialog'）
	var dialog = Clui.createDialog({title:'上传文件，后台数据处理完成后，窗口会自动关闭。',contentId:'queUploadDialog',height:400,buttons:[]});
	//
	function matchFieldNameAndHeader() {
		dsImportMapper.iterate(function(){
			var fldName = this.getFieldValue('fieldCode.fieldName');
			if(dsImportHeader.findByField('headerName', fldName)) {
				this.setFieldValue('importHeader', fldName);
				this.confirm();
			}
		});
		dsImportMapper.refreshField('importHeader');
	}
	
	// 定义签收数据集字段
	var navigation=['orderNo','signName','createDate','signExplanationId','comments'];
	
	// 监听键盘回车事件
	jslet.ui.rootFocusManager.onChangingFocus(function(ele, reverse, dataset, fieldName) {
		var next = true;
		if(dataset.name() === 'dsSignBill'){
			switch(fieldName){
			case 'orderNo':
				//1. 检查订单编号是否正确，订单已签收就报错
				var orderNo = dataset.getFieldValue('orderNo');
				var orderNos = [];
				orderNos.push(orderNo);
				dsOrderNos.query({'orderNos': orderNos, unsigned: 'unsigned'}).done(function(result){
					//a. 查询订单是不是已经签收过
					if(result && result.extraInfo){
						var errorMessageStr = '';
						if(result.extraInfo.orderNos && result.extraInfo.orderNos.length > 0){
							// b.查询签收表中的订单号
							var findOrderNosData = result.extraInfo.orderNos;
							errorMessageStr +='订单号：' + findOrderNosData.toString() + '已经签收,不能重复签收。';
						}
						if(result.extraInfo.canceledOrderNos && result.extraInfo.canceledOrderNos.length > 0){
							// c.已经取消的订单号
							var canceledOrderNos = result.extraInfo.canceledOrderNos;
							errorMessageStr +='订单号：'+ canceledOrderNos.toString() + '已经取消，不能签收。';
						}
						if(errorMessageStr !== ''){
							// c. 如果订单已签收，就提示用户。
							Clui.alert(errorMessageStr);
							next = false;
						}else{
							next = true;
						}
					}
					
				});
				break;
			case 'signName':
				// 2. 检查收件人名称是否是无效的
				var signName = dataset.getFieldValue('signName');
				next = !findSigner(signName);
				if(!next){
					Clui.show('签收人：' + '"' + signName + '"' + '。不规范，请填写正确的收件人姓名。');
				}
				break;
			case 'comments':
				//备注是数据集最后一个字段，按回车以后会新增一条记录
				if(dsSignBill.confirm()){
					var orderNo = dataset.getFieldValue('orderNo');
					var orderNos = [];
					orderNos.push(orderNo);
					// 1. 检查订单号是否正确
					dsOrderNos.query({'orderNos': orderNos, unsigned: 'unsigned'}).done(function(result){
						//a. 查询订单是不是已经签收过
						var errorMessageStr = '';
						if(result && result.extraInfo){
							if(result.extraInfo.orderNos && result.extraInfo.orderNos.length > 0){
								// b.查询签收表中的订单号
								var findOrderNosData = result.extraInfo.orderNos;
								errorMessageStr +='订单号：' + findOrderNosData.toString() + '已经签收,不能重复签收。';
							}
							if(result.extraInfo.canceledOrderNos && result.extraInfo.canceledOrderNos.length > 0){
								// c.已经取消的订单号
								var canceledOrderNos = result.extraInfo.canceledOrderNos;
								errorMessageStr +='订单号：'+ canceledOrderNos.toString() + '已经取消，不能签收。';
							}
						}
						// 如果错误信息不为空就提示用户
						if(errorMessageStr !== ''){
							// c. 如果订单已签收，就提示用户。
							Clui.alert(errorMessageStr);
						}else{
							// 2. 检查收件人是否正确
							var signName = dsSignBill.getFieldValue('signName');
							var orderNo = dsSignBill.getFieldValue('orderNo');
							// 3. 查看该订单号有没有重复
							var findDataByOrderNo = dsSignBill.dataList().filter(function(item){
								return item.orderNo === orderNo;
							})
							// 4. 收件人名称不正确就提示用户
							if(findSigner(signName)){
								Clui.show('签收人：' + '"' + signName + '"' + '。不规范，请填写正确的收件人姓名。');
								// 5. 订单号重复就提示用户
							}else if(findDataByOrderNo && findDataByOrderNo.length > 1){
								Clui.show('订单号：' + orderNo + "已经出现在列表中，不能重复添加。");
							}else{
								dsSignBill.appendRecord();
								dsSignBill.focusEditControl('orderNo');
								dsSignBill.setFieldValue('createDate', new Date(), 0);
								dsSignBill.setFieldValue('siteCode', branchCode);
								dsSignBill.setFieldValue('staffCode', userId);
							}
						}
					});
				}
				break;
			}
		}
		return next;
     });
	 
	// 查询收件人是否在收件人关键词中
	function findSigner(signName){
		//收件人关键词数据集
		var signerData = dsInvalidSigner.dataList();
		if(!signerData || signerData.length === 0){
			return false;
		}
		
		// 检查收件人在收件人关键词中是否存在。
		var signer = signerData.filter(function(item){
			return item.signerName ===  signName;
		})
		if(signer && signer.length > 0){
			return true;
		}else{
			return false;
		}
	}
	// 5. 图片签收，图片上传功能
	// 上传图片的名称和地址
	var signImgArray = {};
	var upload1 = Clui.createCusUpload({
		browse_button:'pickfiles1',filelist:'filelist1',container:'container1',
		resize: false,
		max_file_size: '160kb',
		limits: 99999,
		fileUploaded:function(url, fileName){
			var orderNo = fileName.substr(0, fileName.indexOf('.'));
			// 添加数组元素
			if(!signImgArray[orderNo]){
				signImgArray[orderNo] = url;
			}
		},
		deletes: function(url,fileName){
			var obj = [];
			// 删除数组元素
			var orderNo = fileName.substr(0, fileName.indexOf('.'));
			delete signImgArray[orderNo];
		}
	});
	 
	// 图片上传窗口
	var signImgDialog = Clui.createDialog({
		title: '图片签收',
		contentId: 'signImgDialog',
		width: 600,
        height: 300,
        cancel: function(){
        	signImgArray = {};
        },
        
        buttons:[]
	});
	// 打开图片上传窗口
	window.signImgAction = function() {
		signImgDialog.show();
	};
	
/*	//浏览图片
	var signImgShowDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'signImgShowDialog',
		width: 400,
        height: 400,
        buttons:[]
	});
	window.showSignImg = function(){
		signImgShowDialog.show();
	}*/
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		var extension = ['jpg','gif','png','bmp','BMP','JPG','JPEG','PNG','GIF'];
        var ext = Utils.parseURL(url).file.split('.')[1];
        if($.inArray(ext,extension) !== -1){
        	url = Utils.getImageURL(Utils.getUser(), url);
			Clui.previewImage(url);
		}
	}
	
	var importfields = [{name: 'orderNo', label: '订单编号'},
	                    {name: 'signName', label: '签收人'},
	                    {name: 'signExplanationId', label: '签收说明'},
	                    {name: 'comments', label: '备注'}];
	
	// 五、导入
	// 标记数据是否正确
	var isCorrectData = true;
	//文件上传
	Clui.createCusUpload({
		url: '/cl-restapi/order/importdata/signbill/uploadfile.do?bocode=d_scan_signbill',
		filters : [
			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
		],
		chunk_size: '11mb',
		multipart_params: {},
		isImportFile: true,
		//初始化的时候，绑定事件
		init: {
			FileUploaded: function(up, file, result){	
				//上传成功回调函数
				var data = $.parseJSON(result.response);
				//1. 如果上传有异常就提示用户
				if(data && data.errorCode){
					Clui.alert(data.errorMessage, null, "error");
					//2. 如果没异常就添加在dataset中
				}else if(data.length > 0){
					var dateTime = new Date();
					var signArray = [];
					for (var i = 0, count = data.length; i < count; i++) {
						var signItem = data[i];
						var signObj = {};
						//给一条签收数据赋值。
						signObj.orderNo = signItem.orderNo;
						signObj.signName = signItem.signName;
						signObj.createDate = dateTime;
						var signExplanationId = signExplanationData[signItem.signExplanationId];
						signObj.signExplanationId = signExplanationId;
						signObj.signExplanation = signExplanationId ? signItem.signExplanationId : null;
						signObj.comments = signItem.comments;
						signObj.siteCode = branchCode;
						signObj.staffCode = userId;
						signArray.push(signObj);
					}
					dsSignBill.dataList(signArray);
				}
				dsSignBill.readOnly(false);
				
				var dataList = dsSignBill.dataList();
				//如果表格中有数据，就做按钮流程控制
				if(dataList && dataList.length > 0){
					//按钮控制
					$('#btnAddSign').attr('disabled',true);
					$('#btnImgSign').attr('disabled',true);
					$('#pickfiles').attr('disabled',true);
				}
				$('body').hideLoading();
				
				up.files = [];
			},
			FilesAdded: function (up, files) {	
				$('body').showLoading();
			},
			Error: function() {
				$('body').hideLoading();
			}
		}
	});
	
	
		
	/**
	 * 签收说明检索功能
	 * 
	 * @param lkds 签收说明据集
	 * @param inputValue 输入的字符
	 */
	window.doGetExplanationFilterField = function(lkds, inputValue) {
		return 'explanation';
	};
	var invalidSignerData = {};
	//签收人关键词
	Cache.queryData('d_sg_invalidsigner').done(function(data){
		if(data){
			dsInvalidSigner.dataList(data);
			dsInvalidSigner.fixedFilter('([tenantId]=="' + tenantId + '")');
			dsInvalidSigner.filtered(true);
			// 创建签收人关键词对象
			data.forEach(function(item, index){
				if(!invalidSignerData[item.signerName]){
					invalidSignerData[item.signerName] = item.signerName;
				}
			})
		}
	});
	
	//签收说明
	var signExplanationData = {};
	Cache.queryData('d_sg_signexplanation').done(function(data){
		if(data){
			dsSignExplanation.dataList(data);
			dsSignExplanation.fixedFilter('([tenantId]=="' + tenantId + '")');
			dsSignExplanation.filtered(true);
			// 创建签收说明的对象
			for (var i = 0, count = data.length; i < count; i++) {
				var signExplana = data[i];
				if(!signExplanationData[signExplana.explanation]){
					signExplanationData[signExplana.explanation] = signExplana.explanationId;
				}
			}
		}
	});
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});	
});