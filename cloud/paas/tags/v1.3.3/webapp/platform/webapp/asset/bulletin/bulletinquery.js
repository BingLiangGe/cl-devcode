/*
 * Title: 公告查询JS 
 * Author: summer.wu 
 * Date: 2015-03-06
 */
define(function(require) {

	var $ = require("$"), 
		Clui = require("clui"), 
		jslet = require("jslet-ui"), 
		DataSet = require("./bulletinquery-ds"), 
		Utils = require("common").utils;
	var isWelcome = Utils.request("isWelcome");
	
	var dsDataCriteria=DataSet.dsDataCriteria,
	    dsBulletin=DataSet.dsBulletin;
	
	dsBulletin.recordClass('com.chenlai.cloud.paas.bulletin.Bulletin');
	dsBulletin.queryUrl("/cl-restapi/bulletin/getbulletin.do");
	
	//设置默认值
	datestart = new Date();
	datestart.setHours(0);
	datestart.setMinutes(0);
	datestart.setSeconds(0);
	datestart.setDate(datestart.getDate()-7);
	//设置默认时间为当天23:59:59；
	dateend= new Date();
	dateend.setHours(23);
	dateend.setMinutes(59);
	dateend.setSeconds(59);

	dsDataCriteria.setFieldValue('createTime', datestart, 0);
	dsDataCriteria.setFieldValue('createTime',dateend, 1);
	
	//得到当前网点的code
	var branchCode = sessionStorage.getItem('branchCode');
	
	//欢迎页查询
	function queryWelcomeDetail(){
		if(isWelcome == 'true'){
			isWelcome = 'false';
			dsDataCriteria.dataList(null);
			var eta = new Date();
			eta.setHours(23);
			eta.setMinutes(59);
			eta.setSeconds(59);
			//设置为当前时间的前一个月；
			var etm = new Date();
			etm.setHours(0);
			etm.setMinutes(0);
			etm.setSeconds(0);
			etm.setMonth(etm.getMonth()-1);
			
			dsDataCriteria.setFieldValue('createTime', etm, 0);
			dsDataCriteria.setFieldValue('createTime', eta, 1);
			dsDataCriteria.setFieldValue('receiveBranchCode',branchCode);
			dsBulletin.query(dsDataCriteria.getRecord()).done(function(data){
				if(data){
					//处理附件为null的情况
					var data = data.main;
					for (var i = 0; i < data.length; i++) {
						var  showUrl ="<a target='_blank'  style='color:blue!important' data-href='null' onclick='previewImage(this)'>null</a>";
					if(data[i].attachUrlShow == showUrl){
						data[i].attachUrlShow = "<a target='_blank'  style='color:blue!important' data-href='null' onclick='previewImage(this)'></a>";
						}
					}
					dsBulletin.dataList(data);
					dsBulletin.fixedFilter('([state]=="' + 0 + '")');	
					dsBulletin.filtered(true);
				}
				dsDataCriteria.dataList(null);
				dsDataCriteria.setFieldValue('createTime', datestart, 0);
				dsDataCriteria.setFieldValue('createTime',dateend, 1);
				DataSet.dsDataCriteria.setFieldValue('receiveBranchCode',branchCode);
			});
		}
	}
	// 同步区，等待基础资料加载完才执行
	DataSet.synchronizer.done(function(){
		queryWelcomeDetail();
	});
	
	
	//查询
	function query() {
		if (dsDataCriteria.confirm()) {
			var doneEvent = dsBulletin.query(dsDataCriteria.getRecord());
			if (doneEvent) {
				doneEvent.done(function(result) {
					if (result && result.main) {
						//处理附件为null的情况
						var data = result.main;
						for (var i = 0; i < data.length; i++) {
							var  showUrl ="<a target='_blank'  style='color:blue!important' data-href='null' onclick='previewImage(this)'>null</a>";
						if(data[i].attachUrlShow == showUrl){
							data[i].attachUrlShow = "<a target='_blank'  style='color:blue!important' data-href='null' onclick='previewImage(this)'></a>";
							}	
						}
						dsBulletin.dataList(data);
					}
				})
			}
		  }
		}
	
	// 构建事件
	var event = {
		cancel : function() {
			if (dsDataCriteria) {
				dsDataCriteria.deleteRecord();
				datestart = new Date();
				datestart.setHours(0);
				datestart.setMinutes(0);
				datestart.setSeconds(1);
				datestart.setDate(datestart.getDate()-7);
				//设置默认时间为当天23:59:59；
				dateend= new Date();
				dateend.setHours(23);
				dateend.setMinutes(59);
				dateend.setSeconds(59);

				dsDataCriteria.setFieldValue('createTime', datestart, 0);
				dsDataCriteria.setFieldValue('createTime',dateend, 1);
				DataSet.dsDataCriteria.setFieldValue('receiveBranchCode',branchCode);//设置接收网点的默认值
			}
		},
		
		
		query : function() {
			query();
		},
	};

	var actions =  [
	        		{selector: '#btnCancel', evt:'click', func:event.cancel, actionCode: ''},
	        		{selector: '#btnSearch', evt:'click', func:event.query, actionCode: 'bulletin_query_query'},
	        	];
	
    Utils.createAction('pub_bulletin_query', actions);

	//创建弹出窗
	var dialog = Clui.createDialog({
		title : '公告内容',
		contentId : 'dialogBulletinContent',
		width : 750,
		height : 500,
		buttons:[]
	});

	DataSet.showConfirmPage = function() {
		var bulletinContent = DataSet.dsBulletin.getFieldValue('bulletinContent');
		$("#html").html(bulletinContent);
		dialog.show();
	};
	
	//网点
	window.doGetFilterByBranch=function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		if (c >= '0' && c <= '9') return 'branchCode';
		else return 'branchName';
	};
	
	window.previewImage = function(obj){
		var url = obj.getAttribute('data-href');
		console.log(url)
		
		var extension = ['jpg','gif','png','bmp','BMP','JPG','JPEG','PNG','GIF'];
        var ext = Utils.parseURL(url).file.split('.')[1];
        if($.inArray(ext,extension) !== -1){
			Clui.previewImage(url);
		}else{
			obj.setAttribute('href',url);
			obj.setAttribute('download','download');
		}
		
	}

//	Utils.fireEvent(eventMap);
	Utils.autoPageSize(100);
	jslet.ui.install(null, parent.globalModule.pageDone);

});
	
	