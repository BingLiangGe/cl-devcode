/**
 * Title:目的区域维护
 * Author: Summer.Wu
 * Date: 2015-04-02
 */
define(function(require){
	
	// 引入所需要的第三方包
	var Clui = require("clui"), 
		$ = require('$'),
		jslet = require("jslet-ui"), 
		Utils = require("common").utils,
		DataSet = require("./targetregion-ds"),
		BizCache = require('bizcommon').bizcache;
	
	var BizCommonUtils = require('bizcommon').bizutils;
	var menuId = Utils.request('menuId');
	var user = Utils.getUser();
	
	var destinationQueryDs = DataSet.destinationQueryDs,
		destinationTreeDs = DataSet.destinationTreeDs,
		regionDs = DataSet.regionDs;
	
	regionDs.recordClass("com.chenlai.cloud.tms.quote.quoteregion.QuoteRegion");
	regionDs.queryUrl("/cl-restapi/quoteregion/findtargetregion.do");
	regionDs.submitUrl("/cl-restapi/quoteregion/savetargetregion.do");
	DataSet.regionDs.readOnly(true);
	
	DataSet.destinationTreeDs.queryUrl("/cl-restapi/destination/findalldestination.do");
	DataSet.destinationTreeDs.query().done(function(data){
		if(data.main){
			DataSet.destinationTreeDs.dataList(BizCommonUtils.sortTreeData(data.main, "areaCode", "parentArea"));
		}
	});
	
	//按钮和文本修改为可操作
	var addAndUpdateIsDisable  = true;//新增的时候光标移到插入行上，进入表格选中事件触发enableBtnAndTxt()函数的判断参数
	var enableBtnAndTxt = function(isDisable){
		if(!isDisable){
			$("#btnSubmit").removeAttr("disabled");
			$("#btnDelete").removeAttr("disabled");
			DataSet.regionDs.readOnly(false);
		}
		if(isDisable){
			$("#btnSubmit").attr("disabled",true);
			$("#btnDelete").attr("disabled",true);
			DataSet.regionDs.readOnly(true);
		}
	}
	
	// 表格行选中事件，让按钮文本恢复不可操作
    DataSet.regionDs.datasetListener(function(eventType, dataset) {
         if(eventType==jslet.data.DatasetEvent.AFTERSCROLL){
	       	 if(!addAndUpdateIsDisable){
	       		 //新增触发此事件可以按钮文本可以编辑
	       		enableBtnAndTxt(false);
	       		addAndUpdateIsDisable = true;
	       	 }else{
	       	  enableBtnAndTxt(true);
	       	 }
	       	 
	       	var data = regionDs.getFieldValue("destination");
			var destinationCode = regionDs.getFieldValue("destinationCode");
			if(data == destinationCode){
				return;
			}
			regionDs.setFieldValue("destinationCode",data);
         }
    });
	
	/**
	 * 事件组
	 */
	var events = {
		queryRegion : function() {
			$("body").showLoading();
			var doneEvent = regionDs.query(destinationQueryDs);
			doneEvent.done(function(result) {
				$("body").hideLoading();
				if (result && result.main) {
					//恢复按钮文本不可操作性
					enableBtnAndTxt(true);
					$("#info").removeClass().addClass(""); 
					$("#info").html("");
					console.log('查询成功');
				}
			});
		},
		
		addRegion : function(){
				regionDs.insertRecord();
				addAndUpdateIsDisable = false;
				regionDs.focusEditControl('regionName');
		},
		
		submit : function(){
			var doneEvent = regionDs.submit();
			doneEvent.done(function(result) {
				if(!result){
					return;
				}
				if (result.extraInfo.info) {
					// 刷新缓存
					BizCache.deleteDB('cl-tms-cache-' + user.tenantId, function(result) {
						BizCache.refresh(true, false);
					});
					
					Clui.show(result.extraInfo.info);
					//恢复按钮文本不可操作性
					enableBtnAndTxt(true);
					regionDs.query();
					$("#info").removeClass().addClass(""); 
					$("#info").html("");
				}else{
					Clui.alert(result.errorMessage,null,"warning");
				}
			})
		},
		
		deleteRecord : function(){
			var deleteName = regionDs.getFieldValue("regionName");
			Clui.confirm('确定删除区域组： '+deleteName+'?',function(){
				regionDs.deleteRecord();
				var doneEvent = regionDs.submit();
				doneEvent.done(function(result) {
					if(!result){
						return;
					}
					if (result) {
						Clui.alert(result.extraInfo.info);
						regionDs.query();
					}
				})
			})
		},
		cancel : function(){
			destinationQueryDs.dataList(null);
		}
	}
	
	/**
	 * 动态给按钮加事件
	 */
	var actions =  [
    	{selector: '#btnSearch', evt:'click', func:events.queryRegion, actionCode: 'targetregion_query'},
    	{selector: '#btnCancel', evt:'click', func:events.cancel, actionCode: 'targetregion_query'},
    	{selector: '#btnAdd', evt:'click', func:events.addRegion, actionCode: 'targetregion_edit'},
    	{selector: '#btnSubmit', evt:'click', func:events.submit, actionCode: 'targetregion_edit'},
    	{selector: '#btnDelete', evt:'click', func:events.deleteRecord, actionCode: 'targetregion_edit'}
    ];
	BizCommonUtils.createAction('targetregion_menu', actions);
	
	window.updateQuoteRegion = function() {
		enableBtnAndTxt(false);
		addAndUpdateIsDisable = false;//可编辑
	}
	//操作
	var commandCellRender = {
			createCell: function (otd, colCfg) {
				var oDiv = document.createElement("div");
				var a = document.createElement("a");
				a.innerHTML = '修改';
				a.href = 'javascript:void(0);';
				a.onclick=function(){
						updateQuoteRegion();
	            }
	            oDiv.style.textAlign = 'center';
	            $(oDiv).addClass('tbl-cell-event')
	            otd.appendChild(oDiv);
	            oDiv.appendChild(a);
			}
		};
	
	// 带有特殊列表格
	childFldCfg = { type: "DBTable", dataset: "regionDs",onlySpecifiedCol: true, rowHeight:28,
		columns: [{cellRender: commandCellRender,width: 50, label:'操作'},
		          { field: "regionName" },{ field: "destination" }
		        ]
	};
	
	// 目的区域名称改变时调用此函数验证名称的唯一性
	DataSet.regionDs.onFieldChange(function(fieldName, fieldValue) {
		if(fieldName=='regionName'){
			var regionName = regionDs.getFieldValue("regionName");
			var data = {regionName:regionName};
			Utils.ajax({
				url : "/cl-restapi/quoteregion/verifytargetregionname.do",
				data:data,
				dataType:'json',
				async : false,
				successHandler : function(data) {
					if (!data) {
						$("#info").removeClass().addClass("fa fa-close"); 
						$("#info").html("此名称已存在，请重新输入！");
					}else{
						$("#info").removeClass().addClass(""); 
						$("#info").html("");
					} 
				},
			});
		}
		
		// 树形多选值改变时把值赋给目的地
		if(fieldName=='destinationCode'){
			var output = regionDs.getFieldValue("destinationCode");
			var destination = regionDs.getFieldValue("destination");
			var input = output.toString();
			if(input == destination){
				return;
			}
			regionDs.setFieldValue("destination",input);
		}
		
		//目的地值改变把值赋给树形多选值
		if(fieldName=='destination'){
			var data = regionDs.getFieldValue("destination");
			var destinationCode = regionDs.getFieldValue("destinationCode");
			if(data == destinationCode){
				return;
			}
			regionDs.setFieldValue("destinationCode",data);
		}
		
	});
	
	// 查询条件目的地模糊查询
	window.doGetFilterBydestination = function(lkds2, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9')
			return 'destinationCode';
		else
			return 'destinationName';
	};
	Utils.autoPageSize(200);
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});

	
});