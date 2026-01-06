/*
 * Title: 货物信息
 * Author: bruce.li
 * Date: 2015-05-12
 */
define(function(require, exports, module) {
	
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Clui = require('clui'),
		Cache = require("bizcommon").bizcache,
		DataSet = require('./goods-ds');
	var Utils = require("common").utils;
	var menuId = Utils.request('menuId');
	var ENI = require('common').ENI;

	var BizCommonUtils = require("bizcommon").bizutils;
	//委托客户与收货客户数据集
	Cache.queryData('pub_customer').done(function(data){
		if(data){
			DataSet.customerDs.dataList(data);
		}
	});
	
	//所属仓库
	Cache.queryData('pub_branch').done(function(data){
		if(data){
			DataSet.branchDs.dataList(data);
		}
	})
	
	
	//货物类型
	Cache.queryData('w_pub_goodstype').done(function(data){
		if(data){
			DataSet.goodstypeDs.dataList(data);
		}
	})
	
	//货物保证类型
	Cache.queryData('w_pub_packagetype').done(function(data){
		if(data){
			DataSet.packageTypeDs.dataList(data);
		}
	});
	
	//货物查询
	DataSet.goodsCriteriaDs.insertRecord();
	
	//货物类型属性查询
	DataSet.typeAttrDs.recordClass('com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend');
	DataSet.typeAttrDs.queryUrl('/cl-wms/goodstype/findgoodstype.do');

	//子货物信息
	DataSet.childrenDs.recordClass('com.chenlai.cloud.wms.goods.entity.GoodsSub');
	DataSet.childrenDs.onlyChangedSubmitted(true);
	
	//货物列表
	DataSet.goodsDs.recordClass('com.chenlai.cloud.wms.goods.entity.GoodsMain');
	DataSet.goodsDs.queryUrl('/cl-wms/goods/findlist.do');
	DataSet.goodsDs.submitUrl('/cl-wms/goods/save.do');
	DataSet.goodsDs.autoShowError(true);
	
	//监听表格行记录发生变化时
	DataSet.goodsDs.datasetListener(function(evtType){
		if(evtType ===jslet.data.DatasetEvent.AFTERSCROLL) {
        	var row = this.getRecord();
        	console.log(row);
        	if(!row){
        		removeImage();
        	}else{
	        	GoodsType.rander(row['goodsTypeId']);
	        	var imgUrl = row['imgUrl'];
	        	if(imgUrl){
	        		$("#imageArea").show().attr("src",imgUrl);
	        		$("#w_view_imageArea").attr("src",imgUrl);
	        	}else{
	        		removeImage();
	        	}
	        	//记录如果非新增状态则不可以编辑
	        	if( DataSet.goodsDs.status() != 1){
	        		disableEdit(true)
	        	}
        	
        	}
        	
		}
	});
	//监听 goodsTypeId发送变化时触发
	DataSet.goodsDs.onFieldChange(function(fieldName, fieldValue) {
		if (fieldName == "goodsTypeId") {
			GoodsType.rander(fieldValue);
			//2. infi2015-07-08修改，选择货物类型以后，包装类型会显示该货物类型下面的所有包装，并且给该条货物设置一个包装类型。
			var dataList = DataSet.packageTypeDs.dataList();
			var count = dataList ? dataList.length : 0;
			for(var i = 0 ; i < count; i++){
				if(dataList[i].goodsTypeId == fieldValue){
					DataSet.goodsDs.setFieldValue('packageTypeId', dataList[i].packageTypeId);
					break;
				}
			}
		}
	});

	// 添加事件规则,由寄件网点过滤寄件客户
    var rule = {
    	condition: '[goodsTypeId]',
    	rules: [
    	    {field: "packageTypeId", lookup: {fixedFilter: "[goodsTypeId] == '${goodsTypeId}'"}}
    	]
    };
    
    var rule1 = {
    	condition: '![goodsTypeId]',
		rules:[
			{field: "packageTypeId",lookup: {fixedFilter: "1"}}
		]
	};
    
    //DataSet.goodsDs.contextRules([rule,rule1]);
    DataSet.goodsDs.enableContextRule();
	
	//货物属性
	var GoodsType =  function(){
		//货物属性存储对象
		var attrData = {}
		//初始化方法
		this.init = function(){
			DataSet.typeAttrDs.query().done(function(data){
				var rows = data.main ||[];
				$.each(rows,function(index,row){
					var key = row.goodsTypeId;
					attrData[key] = row;
				})
			});
		}
		//获取货物类型
		this.get = function(goodsTypeId){
			return attrData[goodsTypeId];
		}
		
		this.rander = function(goodsTypeId){
			var goodsTypeObj = GoodsType.get(goodsTypeId) || {};
			var childrenDs =  DataSet.childrenDs ;
			for(var i=1; i<=10;i++){
				var key = 'ext'+i
				if(goodsTypeObj[key]){
					childrenDs.getField(key).label(goodsTypeObj[key]).visible(true);
				}else{
					childrenDs.getField(key).visible(false);
				}
			}
			renderTable();//刷新货物明细表格
		}
		return this;
	}();
	//初始化
	GoodsType.init();
	
	
	//是否禁用編輯
	var disableEdit = function(isDisable){
		if(isDisable){
			DataSet.goodsDs.readOnly(true);
			DataSet.childrenDs.readOnly(true);
			$("#btnNewSub").attr("disabled",true);
			$("#uploadImgArea").attr("disabled",true).val("");
			$("#uploadImgSubmit").attr("disabled",true);
			DataSet.childrenDs.getField("deleteAction").visible(false);
			renderTable();//刷新货物明细表格
			//禁用截图
			disableSelectImage();
		}else{
			DataSet.goodsDs.readOnly(false);
			DataSet.childrenDs.readOnly(false);
			$("#btnNewSub").removeAttr("disabled");
			$("#uploadImgArea").removeAttr("disabled");
			$("#uploadImgSubmit").removeAttr("disabled");
			DataSet.childrenDs.getField("deleteAction").visible(true);
			renderTable();//刷新货物明细表格
		}
	}
	
	//刷新货物明细表格
	var renderTable = function(){
		jslet('#children_fix').renderAll();
	}
	
	// 构建事件
	var events = {
		//查询
		doSearch: function(){
			DataSet.goodsDs.dataList(null);
			$("#imageArea").attr('src', '');
			$("#w_view_imageArea").attr('src', '');
			DataSet.goodsDs.query(DataSet.goodsCriteriaDs.getRecord());
		},
		//清空
		doCancel: function(){
			DataSet.goodsCriteriaDs.cancel();
		},
		//新增
		doNew : function(){
			DataSet.goodsDs.appendRecord();
			DataSet.childrenDs.appendRecord();
			disableEdit(false);	
		},
		//新增
		doEdit : function(){
			disableEdit(false);
		},
		
		//新增
		doCancelEdit : function(){
			DataSet.goodsDs.cancel();
			disableEdit(true);
			//图片选择框取消
			if(imageSelectBox){
				imageSelectBox.cancelSelection();
			}
			removeImage();
		
		},
		//保存
		doSubmit : function(){
			DataSet.goodsDs.submit().done(function(data){
				Clui.show("保存成功。","success");
				renderTable();//刷新货物明细表格
			});
		},
		//导出
		doExport: function(){
			var rows = DataSet.goodsDs.dataList();
			if(!rows || rows.length < 1){
				Clui.alert("没有数据可以导出。。",null,"error");
				return;
			}
			var fileName = '货物信息.csv', data = DataSet.goodsDs.exportCsv(true, true);
			//var blob = new Blob(["\ufeff" + data] , {type: "text/csv;charset=utf8"});
		    //filesaver(blob, fileName);
		    ENI.exports(data, fileName);
		},
		//新增
		doNewSub : function(){
			if( DataSet.goodsDs.dataList()  ==  null || DataSet.goodsDs.dataList().length < 1){
				DataSet.goodsDs.appendRecord();
			}
			DataSet.childrenDs.appendRecord();
		}
	};
	
	//图片裁剪初始化
	var config = {
		 url: '/cl-wms/goods/upload.do',
         success: function(data){
         	if(!data.errorCode && data.url){
         		DataSet.goodsDs.setFieldValue("imgUrl",data.url);
         		Clui.show(data.errorMessage || "图片上传成功.","success");
         	}else{
         		Clui.show(data.errorMessage || "图片上传失败.","error");
         	}
         },
         error:function(jqXHR,textStatus,errorThrown){
        	 console.log(jqXHR);
         }
	}
	
	var imageAreaSelect = Clui.imageAreaSelect(config);
	
	var imageSelectBox = null;
	var disableSelectImage = function(){
		if(!imageSelectBox){
			imageAreaSelect.done(function(ias){
				imageSelectBox = ias;
				imageSelectBox.isDisable = true;
			});
		}else{
			imageSelectBox.isDisable = true;
		}
	}
	
	/**
	 * 清空图片url
	 */
	var removeImage = function(){
		$("#imageArea").removeAttr("src").hide();
		$("#w_view_imageArea").removeAttr("src");
	}
	
	//选择文件时先清空图片名称（作用：防止第二次添加相同图片时图片不更新）
    $("#uploadImgArea").on('click', function(){
    	$("#uploadImgArea").val("");
	});
	
	/**
	 * 按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnSearch', evt:'click', func:events.doSearch, actionCode: 'query'},
		{selector: '#btnCancel', evt:'click', func:events.doCancel, actionCode: 'query'},
		{selector: '#btnNew', evt:'click', func:events.doNew, actionCode: 'edit'},
		{selector: '#btnCancelEdit', evt:'click', func:events.doCancelEdit, actionCode: 'edit'},
		{selector: '#btnEdit', evt:'click', func:events.doEdit, actionCode: 'edit'},
		{selector: '#btnSubmit', evt:'click', func:events.doSubmit, actionCode: 'edit'},
		{selector: '#btnPrint', evt:'click', func:events.doPrint, actionCode: 'query'},
		{selector: '#btnExport', evt:'click', func:events.doExport, actionCode: 'edit'},
		{selector: '#btnNewSub', evt:'click', func:events.doNewSub, actionCode: 'edit'},
		{selector: '#uploadImgArea',actionCode: 'edit'},
		{selector: '#uploadImgSubmit',actionCode: 'edit'}
	];
	BizCommonUtils.createAction('w_goods', actions);
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
});