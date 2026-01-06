define(function(require){
	require('./printreport.css')
	var Clui = require('clui'),
		jslet = require('jslet-ui'),
		DataSet = require('./printreport-ds'),
		Handlebars = require('handlebars'),
		$ = require('$'),
		Utils = require('common').utils;
	
	var BizUtils = require('bizcommon').bizutils;
	
	var menuId = Utils.request('menuId');
	
	var dsPrintTemplate = DataSet.dsPrintTemplate,
		dsReportTemplate = DataSet.dsReportTemplate;
	
	var tenantDs = DataSet.tenantDs;
	tenantDs.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	tenantDs.queryUrl("/cl-restapi/tenant/query.do");
	tenantDs.query().done(function(data){
		dsReportTemplate.setFieldValue('tenantId', data.main[0].tenantId)
	});
	
	var jsSaveReportTemplate = top.jsSaveReportTemplate = function(xmlTemplate){
		var id = currentSet.reportTemplateId;
		Utils.ajax({
			url: "/cl-restapi/report/updatetempalte.do",
			data: {"templateId": id, "templateXml": xmlTemplate},
			seccessHandler: function(data){
				Clui.alert('保存成功！')
			}
		});
	}
	
	var currentSet;
	dsReportTemplate.onFieldChange(function(fldName, fldValue){
		if('tenantId' == fldName){
			dsPrintTemplate.queryUrl('/cl-restapi/report/queryalltempalte.do?tenantId=' + fldValue);
			dsPrintTemplate.query().done(function(data){
				dsPrintTemplate.dataList(data.main);
				if(data.main[0]){
					dsReportTemplate.setFieldValue('reportTemplate',data.main[0].reportTemplateId);
				}else{
					currentSet = null;
				}
			});
		}
		if('reportTemplate' == fldName){
			var datalist = dsPrintTemplate.dataList();
			for(var i in datalist){
				if(datalist[i].reportTemplateId == fldValue){
					currentSet = datalist[i];
					initTablePanel(datalist[i])
				}
			}
		}
	})
	
	dsReportTemplate.setFieldValue('reportTemplate',dsReportTemplate.getFieldValue('dsReportTemplate'));
	
	function initTablePanel(currentSet){
		var source = $('#tplTable').html();
		var template = Handlebars.compile(source)
		var result = template(currentSet);
		$('#designTable').html('').append(result);
	}
	
	//点击事件
	var actions =  [
		{selector: '#btnDesign', evt:'click', func:function(){
//			if(window.CLCef){
			
			if(!currentSet){
				Clui.alert('报表模板不能为空');
				return;
			}
			
			var template = {},detailDataset = [];
			
			template.datasetDefs = [];
			for(var key in currentSet.tableAndColumsn){
				var datasetDef = {},
					value = currentSet.tableAndColumsn[key];
				datasetDef.datasetName = key;
				datasetDef.fieldDefs = [];
				for(var i in value){
					datasetDef.fieldDefs.push({"fieldLen":value[i].fieldLength,"fieldType":value[i].fieldType,"fieldName":value[i].fieldName})
				}
				template.datasetDefs.push(datasetDef);
				
				if(currentSet.masterDataSet != key){
					detailDataset.push(key);
				}
			}
			
			template.variables = currentSet.userDefinedColums;
			
			template.relationDef = [];
			
			if (detailDataset.length > 0) {
				for (var d = detailDataset.length - 1; d >= 0; d--) {
					var relation = {};
					relation.masterDataset = currentSet.masterDataSet;
					relation.detailDataset = detailDataset[d];
					template.relationDef.push(relation);
				}
			} else {
				var relation = {};
				relation.masterDataset = currentSet.masterDataSet;
				relation.detailDataset = '';
				template.relationDef.push(relation);
			}
			
			var dat = Utils.stringifyJSON(template);
			var templateXml = currentSet.templateXml || '';
			window.CLCef.designReport(dat,templateXml);
//		}else{
//			alert("您的浏览器不支持设计报表，请使用辰来极速浏览器。");
//		}
	}, actionCode: 'edit'}
	];
	
	BizUtils.createAction('pub_reporttemplate', actions);
	
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
		
		// 自动定位到输入框
		dsReportTemplate.focusEditControl('tenantId');
	});
});