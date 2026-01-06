/**
 * Title: 公共模块的接口
 * Author: honger.zheng
 * Date: 2015-01-16
 */
define(function(require,exports,module){
	
	module.exports = {
		utils: require('./utils'),
		
		drag: require('./drag'),
		
		handlebars: require('./handlebars'),
		
		synchronizer: require('./synchronizer'),
		
		bizcache: require('./bizcache'),
		
		filter: require('./filter'),
		
		client: require('./client'),
		
		emqttd: require('./emqttd'),
		
		ENI: require('./eni'),
		
		userPref: require('./userpref')
	}
	
});
