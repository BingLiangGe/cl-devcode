/**
 * Title: businessStatistics 
 * Author: tenny.peng 
 * Date: 2015-11-23
 */
define(function(require){
	// 引入所需要的第三方包
	var $ = require('$'),
		jslet = require('jslet-ui'),
		Utils = require('common').utils,
		Clui = require('clui'),
		DataSet = require('./tenantstatistics-ds');
	var BizCommonUtils = require("bizcommon").bizutils;
	var menuId = Utils.request('menuId');
	var echarts_all = require('echarts');
	// 创建各个数据集
	var dsCriteria = DataSet.dsCriteria;
	var dsStatisticsResult = DataSet.dsStatisticsResult;

	// 初始化
	dsStatisticsResult.recordClass('com.chenlai.cloud.boss.tenantstatistics.entity.TenantStatistics');
	dsStatisticsResult.queryUrl('/cl-restapi/tenant/querytenantstatistics.do');
	
	dsCriteria.setFieldValue('statisticalType','1');
	dsCriteria.setFieldValue('tenantState',null);
	
	/**
	 * 事件组
	 */
	var events = {
		doQueryTenant : function() {
			dsStatisticsResult.dataList(null);
			dsStatisticsResult.query(dsCriteria.getRecord()).done(function(data){
				var dataForChart = data.main;
				if(null == dataForChart || 0 == dataForChart.length){
					Clui.alert('没有数据！', null, 'warning');
					return;
				}
				if(1 == dsCriteria.getFieldValue('statisticalType')){
					drawMap(dataForChart);
				}else if(2 == dsCriteria.getFieldValue('statisticalType')){
					drawPie(dataForChart);
				}else{}
			});
		},
		doClearCriteria : function() {
			dsCriteria.dataList(null);
		}
	}
	
	/**
	 * 动态为按钮绑定事件
	 */
	var actions =  [
		{selector: '#btnQueryTenant', evt:'click', func:events.doQueryTenant, actionCode: 'statistics'},
		{selector: '#btnClearCriteria', evt:'click', func:events.doClearCriteria, actionCode: 'statistics'}
	];
	BizCommonUtils.createAction('b_tenant_statistics', actions);
	
	
	// 画地图方法
	function drawMap(dataForChart){
		var myChart = echarts.init(document.getElementById('echarts')); 
		
		option = {
			tooltip : {
				trigger: 'item',
				formatter: "{b} : {c}"
			},
			dataRange: {
				min: 0,
				max: dataForChart[0].value,
				x: 'left',
				y: 'top',
				text:['高','低'],           // 文本，默认为数值文本
				calculable : true
			},
			toolbox: {
				show: true,
				orient : 'horizontal',
				x: 'right',
				y: 'top',
				feature : {
					mark : {show: true},
		            dataView : {show: true, readOnly: false},
		            restore : {show: true},
		            saveAsImage : {show: true}
				}
			},
			series : [
		          {
		        	  type: 'map',
		        	  mapType: 'china',
		        	  mapValueCalculation: 'sum',
		        	  roam: false,
		        	  itemStyle:{
		                  normal:{
		                	  label:{
		                		  show : true
	                		  }
		                  },
		                  emphasis:{
		                	  label:{
		                		  show : true
	                		  }
		                  }
		              },
		        	  data:dataForChart
		          }
            ]
		};
		myChart.setOption(option); 
		window.onresize = myChart.resize;
		addTable(dataForChart);
	}
	
	// 画饼图方法
	function drawPie(dataForChart){
		var myChart = echarts.init(document.getElementById('echarts')); 
		
		var productList = [];
		dataForChart.forEach(function(item,index){
			productList[index] = item;
		});
		
		option = {
		    tooltip : {
		        trigger: 'item',
		        formatter: "{b} : {c} ({d}%)"
		    },
		    legend: {
		        orient : 'vertical',
		        x : 'left',
		        data:productList
		    },
		    toolbox: {
		        show : true,
		        feature : {
		            magicType : {
		                show: true, 
		                type: ['pie', 'funnel'],
		                option: {
		                    funnel: {
		                        x: '25%',
		                        width: '50%',
		                        funnelAlign: 'left',
		                        max: dataForChart[0].value * 4
		                    }
		                }
		            },
		            restore : {show: true},
		            saveAsImage : {show: true}
		        }
		    },
		    calculable : true,
		    series : [
		        {
		            name :'租户数量',
		            type : 'pie',
		            radius : '55%',
		            center : ['50%', '60%'],
		            itemStyle : {
		                normal : {
		                    label : {
		                    	show : true,
		                        formatter : '{b} : {c} ({d}%)'
	                        },
					        labelLine : {
					        	show : true
					        }
	                    }
		            },
		            data: dataForChart
		        }
		    ]
		};
		myChart.setOption(option); 
		window.onresize = myChart.resize;
		addTable(dataForChart);
	}
	
	function addTable(dataForChart) {
		var div = document.getElementById("rank");
		var table = '<table style="width:auto;text-align:left;">'
					+'<caption align="top">排行榜</caption>';
		for(var i=0; i < dataForChart.length; i++){
			table += '<tr><td>' + dataForChart[i].name + '----' + dataForChart[0].value + '</td></tr>'
		}
		table += '</table>';
		div.innerHTML = table;
	}
	
	// 展示jslet控件效果
	jslet.ui.install(null,function(){
		parent.globalModule.pageDone(menuId);
	});
	
});
