/**
 * Title: goodspayment-ds  
 * Author: arvin.yang
 * Date: 2015-08-21
 * 客户货款结算功能   页面数据模型
 * */
define(function(require,exports,module){
	var $ = require("$");
	
	var fields = [
          { name:'receiverDestination', label:'目的地'},
          { name:'sendTime', label:'寄件时间'},
          { name:'senderCustomer', label:'寄件客户'},
          { name:'receiverCustomer', label:'收件客户'},
          { name:'pickupUserCode', label:'取件员'},
          { name:'totalQuantity', label:'件数'}
		];
	
	var $momBox = $("#memory-box");
	
	var builder = function(){
		$.each(fields,function(index,data){
			var filedHtml = buildField(data);
			$momBox.append(filedHtml);
		});
	}
	
	/**
	 * 构建字段
	 */
	var buildField = function(field){
		 var template = '<label class="checkbox-inline"><input type="checkbox" value="'+field.name+'"> '+field.label+'</label>';
		return template;
	}
	
	var thisExports = {
		// 全选
		checkAll : function(){
			var chcekArr = $(":checkbox",$momBox);
			chcekArr.each(function(){
				this.checked = true;
			});
		},
		// 清空
		clearAll : function(){
			var chcekArr = $(":checkbox",$momBox);
			chcekArr.each(function(){
				this.checked = false;
			});
		},
		// 是否启用记忆功能，目前根据是否有勾选框来进行判断是否启用
		isEnable : function(){
			var chcekArr = $("input:checked",$momBox);
			if(chcekArr.size() > 0){
				return true;
			}
			return false;
		},
		/**
		 * 获取选择字段 返回数组：["receiverDestination", "sendTime", "senderCustomer"]
		 */
		getValues : function(){
			var chcekArr = $("input:checked",$momBox);
			var values = [];
			if(chcekArr.size() > 0){
				chcekArr.each(function(){
					values.push(this.value);
				});
			}
			return values;
		}
	}
	
	// 构建
	builder();
	module.exports = thisExports;
});