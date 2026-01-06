<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>辰来支付-Java Demo</title>
<style>
.box{width: 500px;margin: 10px auto;border: 2px solid #7C7B7B;}
.box div{ margin: 10px 5px;}
.box label{ display: inline-block;width: 120px; text-align: right;}
.box input{  width: 250px;}
.box .buttons{ text-indent: 127px;}
</style>
</head>
<body>
<form name="clpaySubmit" method="post" action="submitPay.do" target="_blank" >
	<div class="box">
		<div><label>产品编号：</label> <input name="productCode" value="${productCode}"></div>
		<div><label>业务编号：</label> <input name="businessNo" value="B00001"></div>
		<div><label>商品名称：</label> <input name="subject" value="iPhone6s Plus"></div>
		<div><label>商品描述：</label> <input name="body" value="Apple iPhone6s Plus"></div>
		<div><label>商品金额：</label> <input name="totalFee" value="0.01"></div>
		<div><label>Notify页面：</label> <input name="notifyUrl" value="${notifyUrl}"></div>
		<div><label>Retun页面：</label> <input name="returnUrl" value="${returnUrl}"></div>
		<div class="buttons"><button type="submit">支付</button></div>
	<div>
</form>
</body>
</html>