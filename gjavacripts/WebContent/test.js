


function testJs(){
	
}

//对象
var empty ={};

//对象
var point = {
		x:0,
		y:0
};

//对象
var point1 = {
	x:point.x,
	y:point.y
};
//对象
var book = {
	 "bookname":"jack",
	 "price":"120",
	 "for":"allblance",
	 author:{
		 firstname:'jack',
		 secondname:'lucy'
	}
};

var p = {x:1,y:2};
var o = Object.create(p);
p.isPrototypeOf(o)
Object.prototype.isPrototypeOf(o);


//classof函数
function classOf(o){
	if(o ===null){
		return "Null";
	}
	if(o ===undinfined){
		return "Undinfined";
	}
   return Object.prototype.toString().call(o).slice(8,-1);
}

classOf(null); //"Null"
classOf(1); //Number
classOf(false); //Boolean
classOf(/./); //RegExp
classOf(window); //Window
classOf();

//声明一个数组
var a = [];
a[0] = "jack";
a[1] = "haha";
a.push("zero");
a.push("one");
a.push("two");
a.push("three");

//定义javaScript函数

function printprops(o){
	for(var p in o){
		console.log("p"+p);
	}
}

