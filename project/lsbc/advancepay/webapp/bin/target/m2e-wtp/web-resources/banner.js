
function Banner(config) {
	var self = this;
	var carousel;
	this.speed = config.speed || 7000;
	this.$banner = $(config.banner);

	this.$btns = $('.banner-btns li');

	this.$banner.hide();

	this.index = 0;
	this.len = this.$banner.size();

	this.showItem(this.index);
	
	carousel = setInterval(function(){self.marquee();}, this.speed);

	this.$btns.click(function() {
		self.index = self.$btns.index(this);
		self.showItem(self.index);
	}).hover(function(){
		if(carousel){
			clearInterval(carousel);
		}
	},function(){
		carousel = setInterval(function(){self.marquee();}, self.speed);
	});
	
}

Banner.prototype = {
	marquee: function() {
		if (this.index++ >= this.len - 1) {
			this.index = 0;
		}
		this.showItem(this.index);			
	},

	showItem: function(n) {
		this.$banner.fadeOut('slow');
		this.$banner.eq(n).fadeIn('slow');

		this.$btns.removeClass('active');
		this.$btns.eq(n).addClass('active');
	},

	initBtn: function() {

	}
}

new Banner({banner: '.banner'});

initPage();

function initPage(){
	var h = $(window).height() - 90;
	$('.banners').height(h);
}

var resizeTimeout = null;
$( window ).resize(function() {
	clearTimeout(resizeTimeout);
	resizeTimeout = setTimeout(initPage, 500);
});

	
