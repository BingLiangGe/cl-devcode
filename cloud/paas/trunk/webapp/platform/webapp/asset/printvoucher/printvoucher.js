/**
 * Title: 打印创建
 * Author: vincent.deng
 * Date: 2015-03-23
 */
define(function(require){
	require('./printvoucher.css');
	
	var common = require('common');
	
	// 引入所需要的第三方包
	var $ = require("$"),
		jslet = require("jslet-ui"),
		Utils = common.utils,
		Clui = require("clui"),
		Handlebars = require('handlebars'),
		Drag = common.drag,
		DataSet = require("./printvoucher-ds");
	
	var BizCache = require('bizcommon').bizcache;
	var BizUtils = require('bizcommon').bizutils;
	
	var menuId = Utils.request('menuId');
		
	//取得数据集
	var dsTempalte = DataSet.dsTempalte,	
	dsTemplateInfo = DataSet.dsTemplateInfo,
	dsDetail = DataSet.dsTempalteDetail;
	
	var tenantDs = DataSet.tenantDs;
	tenantDs.recordClass('com.chenlai.cloud.paas.tenant.entity.Tenant');
	tenantDs.queryUrl("/cl-restapi/tenant/query.do");
	tenantDs.query();
	
	dsTemplateInfo.queryUrl("/cl-restapi/printvoucher/findfields.do");
	
	var waybillFields = [],subbillFields = [];
	
	//获取打印设置字段
	dsTempalte.onFieldChange(function(fldName, fldValue) {
		if(fldName == 'orderType') {
			initPanelImg(fldValue);
			fldValue = Number(fldValue);
			if(fldValue == 1){
				$('#subOrder').hide();
				dsTempalte.setFieldValue('isLabel',0);
				if(waybillFields.length > 0){
					createPrintPanel(waybillFields);
				}else{
					dsTemplateInfo.query({"businessType": 1}).done(function(data){
						waybillFields = data.main;
						createPrintPanel(data.main);
					});
				}
			} else {
				$('#subOrder').show();
				dsTempalte.setFieldValue('isLabel',1);
				if(subbillFields.length > 0){
					createPrintPanel(subbillFields);
				}else{
					dsTemplateInfo.query({"businessType": fldValue}).done(function(data){
						subbillFields = data.main;
						createPrintPanel(data.main);
					});
				}
			}
			dsDetail.dataList(null);
		}
	})
	
	/**
	 * 事件组
	 */
	var events = {
		save : function(){
			var backImageNameUrl = dsTempalte.getFieldValue("backimageNameUrl");
			var templateName = dsTempalte.getFieldValue("templateName");
			var pageHeight = dsTempalte.getFieldValue("pageHeight");
			var pageWidth = dsTempalte.getFieldValue("pageWidth");
			if(!templateName){
				//模板名称不能为空
				Clui.show(Clui.C.W0001);
				return;
			}
			if(!pageHeight){
				//页高不能为空
				Clui.show(Clui.C.W0002);
				return;
			}
			if(!pageWidth){
				//页宽不能为空
				Clui.show(Clui.C.W0003);
				return;
			}
			if(dsDetail.recordCount() == 0){
				//打印字段不能为空
				Clui.show(Clui.C.W0004);
				return;
			}
			else if(!backImageNameUrl){
				//请先上传面单模板
			   Clui.show(Clui.C.W0006);
			   return;
			}
			
			dsTempalte.submitUrl("/cl-restapi/printvoucher/savetemplet.do");
			dsTempalte.submit().done(function(data){
				 if(!data) { 
				        return;
				    }
				Clui.show(Clui.C.S001);
				dsTempalte.dataList(null);
				dsTempalte.insertRecord();
				$('.drag').remove();
				dsTempalte.setFieldValue('orderType',1);
			});
		}
	};
	
	//点击事件
	var actions =  [
		{selector: '#btnSave', evt:'click', func:events.save, actionCode: 'edit'}
	];
	BizUtils.createAction('pub_printtemplate', actions);
	
	//文件上传
	Clui.createCusUpload({
		browse_button: 'pickfiles',container: 'container',filelist: 'filelist',
		resize: false,
		max_file_size: '1mb',
		fileUploaded:function(url,fileName){
			var val = dsTempalte.getFieldValue('orderType');
			val == 2 ? window.localStorage.clPrintUrl_2 = url : window.localStorage.clPrintUrl_1 = url;
			initPanelImg(val);
		},
		deletes: function(url,fileName){
			
		}
	});
		
	//helper
	function createPrintPanel(data){
		var source = '{{#each this}}<option value="{{fieldCode}},{{boCode}},{{fieldName}}">{{fieldName}}</option>{{/each}}';
		var template = Handlebars.compile(source);
		$('#fieldSelect').html('').append(template(data));
	}
	
	Clui.createContextMenu({
		context: '.contextable',
		menu: [{
			name: '设为标签',
			handler: function(target) {
				target.style.background = '#FAD7D7';
				var code = $(target).attr('data-code');
				var found = dsDetail.findByField('fieldCode', code);
				if(found){
					dsDetail.setFieldValue('type', 3);
	            	dsDetail.confirm();
				}
			}
		},
		{
			name: '设为文本',
			handler: function(target) {
				target.style.background = '#eee';
				var code = $(target).attr('data-code');
				var found = dsDetail.findByField('fieldCode', code);
				if(found){
					dsDetail.setFieldValue('type', 1);
	            	dsDetail.confirm();
				}
			}
		},
		{
			name: '宽：<input name="w"/> mm',
			handler: function(target) {
				!function(target){
					$('input[name="w"]').off('change');
					$('input[name="w"]').one('change', function(){
						var width = recalculate($(this).trim());
						target.style.width = width + 'px';
						var code = $(target).attr('data-code');
						var found = dsDetail.findByField('fieldCode', code);
						if(found){
							dsDetail.setFieldValue('width', $(this).trim());
			            	dsDetail.confirm();
						}
					})
				}(target);
			}
		},
		{
			name: '高：<input name="h"/> mm',
			handler: function(target) {
				!function(target){
					$('input[name="h"]').off('change');
					$('input[name="h"]').one('change', function(){
						var height = recalculate($(this).trim());
						target.style.height = height + 'px';
						var code = $(target).attr('data-code');
						var found = dsDetail.findByField('fieldCode', code);
						if(found){
							dsDetail.setFieldValue('height', $(this).trim());
			            	dsDetail.confirm();
						}
					})
				}(target);
			}
		},
		{
			name: '删除',
			handler: function(target) {
				var code = $(target).attr('data-code');
	        	var found = dsDetail.findByField('fieldCode', code);
	        	$(target).remove();
	        	found && dsDetail.deleteRecord();
			}
		}]
	});
	
	$(document).on('contextmenu', '.contextable', function(){
		var width = this.offsetWidth;
		var height = this.offsetHeight;
		$('input[name="w"]').val(calculate(width));
		$('input[name="h"]').val(calculate(height));
	});
	
	Clui.createContextMenu({
		context: '.constant',
		menu: [{
			name: '删除',
			handler: function(target) {
				var code = $(target).attr('data-code');
	        	var found = dsDetail.findByField('fieldCode', code);
	        	$(target).remove();
	        	found && dsDetail.deleteRecord();
			}
		}]
	})
	
	$('#fieldInput').on('keydown', function(e){
		e = window.event || e;
		var keyCode = Utils.getKeyCode(e);
		if(keyCode == 13){
			var value = $(this).trim();
			if(!value){
				Clui.alert('常量值不能为空');
				return;
			}
			var drag = $('<span class="drag constant" data-code="'+value+'" data-bocode="constant">'+value+'</span>');
			dragable(drag);
		}
	})
	
	$('#fieldSelect').on('change', function(){
		
		if(!dsTempalte.dataList().length){
			return;
		}
		
		var arr = this.value.split(',');
		
		var drag = $('<span class="drag contextable" data-code="'+arr[0]+'" data-bocode="'+arr[1]+'">'+arr[2]+'</span>');
		
		dragable(drag);
        
	});
	
	function dragable(drag){
		
		$('#imgPanel').append(drag);
		var $pimg = $('#pimg');
		
		var right = $pimg.width() - drag.width(), 
			bottom = $pimg.height() - drag.height();
		
		var dnd = new Drag(drag[0], drag[0], { opacity: 100, keepOrigin: false ,area: { left: 0, right:right , top: 0, bottom: bottom}});
		
		dnd.ondrop = function(){
			var proxy = $(this),
			code = proxy.attr('data-code'),
        	bocode = proxy.attr('data-bocode'),
			position = {'left':proxy.position().left,'top':proxy.position().top};
			
			var found = dsDetail.findByField('fieldCode', code);
            if(position.left > 0 && !found){
            	dsDetail.appendRecord();
            	dsDetail.setFieldValue('boCode', bocode);
            	dsDetail.setFieldValue('fieldCode', code);
            	dsDetail.setFieldValue('coordinateX', calculate(position.left));
            	dsDetail.setFieldValue('coordinateY', calculate(position.top));
            	if(bocode == 'constant'){
            		dsDetail.setFieldValue('type', 0);
            	}
            	dsDetail.confirm();
            	
            }else if(position.left > 0 && found){
            	dsDetail.setFieldValue('coordinateX', calculate(position.left));
            	dsDetail.setFieldValue('coordinateY', calculate(position.top));
            	dsDetail.confirm();
            }else if(position.left < 0 && found){
            	dsDetail.deleteRecord();
            }
		}
		
	}
	
	//初始化
	function initPanelImg(val){
		if(window.localStorage.clPrintUrl_1 || window.localStorage.clPrintUrl_2){
			clPrintUrl = val == 2 ? window.localStorage.clPrintUrl_2 : window.localStorage.clPrintUrl_1;
			//判断url是否为文件名称
			if (!Utils.isUrl(clPrintUrl)) {
				clPrintUrl = Utils.getImageURL(Utils.getUser(), clPrintUrl);
			}
			$('#imgPanel').html('').append('<img id="pimg" src="'+clPrintUrl+'" />');
			dsTempalte.setFieldValue("backimageNameUrl",clPrintUrl);
			setTimeout(function(){
				var p = document.getElementById('pimg');
				dsTempalte.setFieldValue("pageWidth",calculate(p.width));
				dsTempalte.setFieldValue("pageHeight",calculate(p.height));
				dsTempalte.setFieldValue("bWidth",calculate(p.width));
				dsTempalte.setFieldValue("bHeight",calculate(p.height));
			},500)
		}
	}
	
	var dpi = Utils.getDPI();
	var ratio = (25.4 / dpi[0]).toFixed(3);//0.265
	
	function calculate(val){
		return (val*ratio).toFixed(0);
	}
	
	function recalculate(val){
		return (val/ratio).toFixed(0);
	}
	
	// 租户按编码及名称搜索
	window.doGetTenantFilterField = function(lkds, inputValue) {
		var c = inputValue.substring(0, 1);
		var reg = /^[0-9a-zA-Z]+$/;
		if (reg.test(c)) return 'tenantCode';
		else return 'tenantName';
	};
	
	// 展示jslet控件效果
	jslet.ui.install(null, function(){
		parent.globalModule.pageDone(menuId);
		
		// 自动定位到输入框
		dsTempalte.focusEditControl('tenantId');
	});
});