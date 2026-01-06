/*
 * Title: 签收件
 * Author: infi.wang
 * Date: 2015-08-14
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		Highcharts = require('highcharts'),
		Cache = require("common").bizcache,
		Moment = require('moment'),
		DataSet = require('./signbill-ds'),
		Filesystem = require('common').filesystem;
	//创建Tab页
	Clui.createTabPanel();
	
	var	dsInvalidSigner = DataSet.dsInvalidSigner,
		dsSignExplanation = DataSet.dsSignExplanation,
		dsSignBill = DataSet.dsSignBill,
		dsOrderNos = DataSet.dsOrderNos,
		dsSignBillTemplate = DataSet.dsSignBillTemplate;
	// 五、数据导入
	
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
	var tenantId = sessionStorage.getItem('tenantId');
	var branchCode = sessionStorage.getItem('branchCode');
	var userCode = sessionStorage.getItem('userCode');
	//数据集只读
	dsSignBill.readOnly(true);
	//事件组
	var events = {
		addSign: function(){
			dsSignBill.readOnly(false);
			
			// 签收件集合数据
			var signData = dsSignBill.dataList();
			// 1. 如果签收集合为空，就直接新增一条
			if(!signData || signData.length ===0){
				dsSignBill.appendRecord();
				dsSignBill.focusEditControl('orderNo');
				dsSignBill.setFieldValue('createDate', new Date(), 0);
				dsSignBill.setFieldValue('siteCode', branchCode);
				dsSignBill.setFieldValue('staffCode', userCode);
				
				// 2. 如果签收集合有数据，就判断当前填写的数据是否正确，只有数据正确以后才能新增吓一条数据
			}else if(dsSignBill.confirm()){ 
				var orderNo = dsSignBill.getFieldValue('orderNo');
				var orderNos = [];
				orderNos.push(orderNo);
				// 1. 检查订单号是否正确
				dsOrderNos.query({'orderNos': orderNos, unsigned: 'unsigned'}).done(function(result){
					if(result && result.main && result.main.length > 0){
						Clui.show('该订单号或已经签收，不能重复签收。');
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
							dsSignBill.setFieldValue('staffCode', userCode);
						}
					}
				});
			}else{
				Clui.show('请填写正确的签收件数据。');
			}
			
		},
		deleteSign: function(){
			if(dsSignBill.selectedRecords()){
				dsSignBill.deleteRecord();
				dsSignBill.readOnly(true);
			}
		},
		imgSign: function(){
			signImgDialog.show();
		},
		import: function(){
			showQueUplDialg();
		},
		download: function(){
			var fileName = '签收导入模板.csv', data = dsSignBillTemplate.exportCsv(true, true);
			Utils.exportsGbkCSV(data, fileName);
		},
		save: function(){
			if(dsSignBill && dsSignBill.confirm() && dsSignBill.dataList()){
				var signData = dsSignBill.dataList();
				// 订单编号数组
				var orderNos = [];
				
				// 签收人关键字约束
				var badSignNames = [];
				var signerData = dsInvalidSigner.dataList();
				// 导入数据正确性
				var isErrorMassage = false;
				// 是否有空值
				var isNameOrNoNull = false;
				// 订单号是否有重复
				var isRepetitionOrderNo = false;
				
				// 当前时间
				var nowDateTime = new Date();
				var isErrorTime = false;//标记错误时间
				signData.forEach(function(item, index){
					// 如果签收人或订单编号为空就提示用户
					if(!item.orderNo || item.orderNo.trim() === '' 
						|| !item.signName || item.signName.trim() ===''){
						isNameOrNoNull= true;
					}
					if($.inArray(item.orderNo, orderNos) < 0){
						orderNos.push(item.orderNo);
					}else{
						isRepetitionOrderNo = true;
					}
					// 查询导入的时候有没有格式错误，或者违反约束的
					if(item && item.errorMessage && item.errorMessage !== ''){
						isErrorMassage = true;
					}
					// 检查签收人名称是否正规
					var signer = signerData.filter(function(sitem){
						return sitem.signerName === item.signName;
					})
					if(signer && signer.length > 0){
						badSignNames.push(item.signName)
					}
					var createDate = item.createDate;
					if(nowDateTime < createDate || (nowDateTime - createDate)/(1000*60*60*24) > 30){
						isErrorTime = true;
					}
				})
				if(!orderNos || orderNos.length === 0){
					Clui.show('无数据提交');
					return false;
				}
				if(isNameOrNoNull){
					Clui.show('订单号和签收人是必填项，不能为空');
					return false;
				}
				//1. 判断订单编号是否正确，订单已经签收过也不允许重复签收
				dsOrderNos.query({'orderNos': orderNos, unsigned: 'unsigned'}).done(function(result){
					// a1. 订单号有重复，不能保存
					if(isRepetitionOrderNo){
						Clui.show('订单号有重复，不能执行保存操作')
						return false;
					}
					
					//a2. 查询订单是不是已经签收过
					if(result && result.main && result.main.length > 0){
						// a.查询签收表中的订单号
						var findOrderNosData = result.main;
						var findOrderNos = [];
						findOrderNosData.forEach(function(item, index){
							if($.inArray(item.orderNo, findOrderNos) < 0){
								findOrderNos.push(findOrderNosData);
							}
						});
						// b.判断哪些列表中的哪些订单号是不正确的。
						var badOrderNos = [];
						orderNos.forEach(function(item, index){
							if($.inArray(item, findOrderNos[0]) >= 0){
								badOrderNos.push(item);
							}
						})
						// c. 如果订单已签收，就提示用户。
						if(badOrderNos && badOrderNos.length > 0){
							Clui.show('订单号：' + badOrderNos.toString() + '已经签收,不能重复签收。');
							return false;
						}
					}
					
					//2. 判断导入的数据是否有错误的数据，如果有，也不允许保存
					if(isErrorMassage){
						Clui.show('导入的数据有错误，请导入正确的数据。');
						return false;
					}
					//3. 判断签收人是否正确，通过签收人关键词过滤
					if(badSignNames && badSignNames.length > 0){
						Clui.show('签收人：' + badSignNames.toString() + '。不规范，请填写正确的收件人姓名。');
						return false;
					}
					//4. 判断时间是否正确
					if(isErrorTime){
						Clui.show('签收时间不能大于当前系统时间，不能小于小于当前日期前30天');
						return false;
					}
					//5. 如果数据正确，就执行保存操作
					dsSignBill.submit().done(function(result){
						dsSignBill.dataList(null);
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
					dsSignBill.setFieldValue('staffCode', userCode);
				}
				dsSignBill.readOnly(false);
				signImgDialog.close();
				signImgArray = {};
				$('#filelist1').html('');
			}
		}
	};
	var actions =  [
	    {selector: '#btnAddSign', evt:'click', func:events.addSign, actionCode: 'edit'},
	    {selector: '#btnDelete', evt:'click', func:events.deleteSign, actionCode: 'edit'},
	    {selector: '#btnImgSign', evt:'click', func:events.imgSign, actionCode: 'query'},
		{selector: '#btnImport', evt:'click', func:events.import, actionCode: 'import'},
		{selector: '#btnDownload', evt:'click', func:events.download, actionCode: 'query'},
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'edit'},
		{selector: '#btnsignImgConfirm', evt:'click', func:events.signImgConfirm, actionCode: 'edit'},
	];
	Utils.createAction("d_scan_signbill", actions);
	
	// 3. 文件导入
	//创建文件上传框数据集（contentId 是HTML页面的一个div id='queUploadDialog'）
	var dialog = Clui.createDialog({title:'上传文件',contentId:'queUploadDialog',height:400,buttons:[]});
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
					if(result && result.main && result.main.length > 0){
						next = false;
						Clui.show('该订单号或已经签收，不能重复签收。');
					}else{
						next = true;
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
						if(result && result.main && result.main.length > 0){
							Clui.show('该订单号或已经签收，不能重复签收。');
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
								dsSignBill.setFieldValue('staffCode', userCode);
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
		if(!signerData){
			return true;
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
		max_file_size: '150kb',
		limits: 99999,
		init:{
			FileUploaded:function(up,file,result){
				var url=result.response.replace(/\"/g,'');
				name = file.name;
				var orderNo = name.substr(0, name.indexOf('.'));
				// 添加数组元素
				if(!signImgArray[orderNo]){
					signImgArray[orderNo] = url;
				}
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
	
	//浏览图片
	var signImgShowDialog = Clui.createDialog({
		title: '图片预览',
		contentId: 'signImgShowDialog',
		width: 400,
        height: 400,
        buttons:[]
	});
	window.showSignImg = function(){
		signImgShowDialog.show();
	}
	
	// 五、导入
	// 标记数据是否正确
	var isCorrectData = true;
	//导入文件的对话框
	function showQueUplDialg(){

		dialog.show();
		//文件上传
		Clui.createQueUpload({
			browse_button:'uploader',
			url: '/cl-restapi/order/importdata/uploadfile.do?bocode=d_scan_signbill&keybocode=d_scan_signbill',
			filters : [
    			{title : 'Excel files', extensions : 'xls,xlsx,csv'}
			],
			chunk_size: '11mb',
			multipart_params: {},
			//初始化的时候，绑定事件
			init:{
				FileUploaded:function(up,file,result){	
					//上传成功回调函数
					var data = $.parseJSON(result.response);
					//1. 如果上传有异常就提示用户
					if(data && data.errorCode){
						Clui.alert(data.errorMessage, null, "error");
						//2. 如果没异常就添加在dataset中
					}else if(data.length > 0){
						var repeatOrderNo = [];
						var dateTime = new Date();
						for (var i = 0, count = data.length; i < count; i++) {
							var signBill = data[i];
							//3. 查询该订单是否已经出现在列表中
							if(!dsSignBill.findByField('orderNo', signBill.orderNo)){
								dsSignBill.appendRecord();
								dsSignBill.setFieldValue('orderNo', signBill.orderNo);
								dsSignBill.setFieldValue('signName', signBill.signName);
								dsSignBill.setFieldValue('createDate', dateTime);
								var signExplanationId = signBill.idMap.signExplanationId;
								dsSignBill.setFieldValue('signExplanationId', signExplanationId);
								dsSignBill.setFieldValue('comments', signBill.comments);
								dsSignBill.setFieldValue('siteCode', branchCode);
								dsSignBill.setFieldValue('staffCode', userCode);
								dsSignBill.setFieldValue('errorMessage', signBill.errorMessage);
								// 有错误信息，就标记数据不正确。这个状态用于数据保存时候做判断。
							}else{
								if($.inArray(signBill.orderNo, repeatOrderNo) < 0){
									repeatOrderNo.push(signBill.orderNo);
								}
							}
						}
						if(repeatOrderNo && repeatOrderNo.length > 0){
							var orderNos = repeatOrderNo.toString();
							Clui.alert('订单号：' + orderNos + "已经出现在上传列表，不能重复添加。", null, "error");
						}
					}
					dialog.close();
					dsSignBill.readOnly(false);
				},
				FilesAdded: function (up, files) {	
					//限制文件上传的个数
				    $.each(up.files, function (i, file) {
				        if (up.files.length <= 1) {	
				            return;
				        }
				        up.removeFile(file);
				    });
				},
			}
		});
	};
		
	/**
	 * 签收说明检索功能
	 * 
	 * @param lkds 签收说明据集
	 * @param inputValue 输入的字符
	 */
	window.doGetExplanationFilterField = function(lkds, inputValue) {
		return 'explanation';
	};
	//签收人关键词
	Cache.queryData('d_sg_invalidsigner').done(function(data){
		if(data){
			dsInvalidSigner.dataList(data);
			dsInvalidSigner.fixedFilter('([tenantId]=="' + tenantId + '")');
			dsInvalidSigner.filtered(true);
		}
	});
	
	//签收说明
	Cache.queryData('d_sg_signexplanation').done(function(data){
		if(data){
			dsSignExplanation.dataList(data);
			dsSignExplanation.fixedFilter('([tenantId]=="' + tenantId + '")');
			dsSignExplanation.filtered(true);
		}
	});
	Utils.autoPageSize(160);
	// 展示jslet控件效果
	jslet.ui.install(null,parent.globalModule.pageDone);
});