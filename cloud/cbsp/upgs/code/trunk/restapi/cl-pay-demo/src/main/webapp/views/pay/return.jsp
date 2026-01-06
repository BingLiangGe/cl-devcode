<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>辰来支付平台 - 错误页面</title>
<style>
.box{width: 500px;height:200px;margin: 100px auto;border: 2px solid #7C7B7B;}
.box .code {font-size: 28px;font-weight: bold;font-family: "微软雅黑";color: #077955;margin: 25px 0px 10px 50px;}
.box .message { margin-left: 50px;font-family: "微软雅黑";}
</style>
</head>
<body>
	<div class="box">
		<div class="code"><label >支付成功</label></div> 
		<div class="message"><span >支付订单号【${payNo}】,业务编号【${businessNo}】</span></div> 
	</div>
</body>
</html>