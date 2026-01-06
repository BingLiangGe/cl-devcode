/**
 * 库位分配，上架确认、下架确认业务对象抽取的共用方法
 * Author: infi.wang
 * Date: 2015-05-27
 */
define(function(require,exports,module){
	var $ = require('$'),
	Utils = require("common").utils,
	Clui = require("clui");
	module.exports = {
	   	/**
		 * 创建库位内容的html代码
		 * 
		 * @param fieldValue 显示文字
		 * @param 已经存在货物的比例
		 * @param 现在放进去的货物体积比例
		 */
	   	createCellHtml: function(fieldValue, previousRatio, nowRatio){
			var html = '<div class="col-sm-12">'
				+ '<div>' + fieldValue + '</div>'
				+ '<div class="per col-sm-12">'
				+ '<p class="per1" style="width: '+ previousRatio +'%;"></p><p class="per2" style="width: '+ nowRatio +'%;"></p>'
				+ '</div>'
				+ '</div>';
			return html;
		},
		/**
		 * 字符串左侧填充0
		 * 
		 * @param 目标对象
		 * @param 格式化的长度
		 * @param 填充的对象(字符)
		 */
		padLeft: function padLeft(targetStr, length, fillChar){
			if(targetStr.length >= length){
				return targetStr;
			}else{
				var differenceLength = length - targetStr.length;
				var resultStr;
				for(var i = 0; i < differenceLength; i++){
					resultStr = fillChar + targetStr;
				}
				return resultStr;
			}
		}
	};
});
/*引用
Allocationutils = require('allocationutils')
调用方法
Allocationutils.createCellHtml()*/