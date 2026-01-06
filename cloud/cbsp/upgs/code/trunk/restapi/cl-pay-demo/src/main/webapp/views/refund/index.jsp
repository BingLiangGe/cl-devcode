<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>退款-Java Demo</title>
<style>
.box{width: 500px;margin: 10px auto;border: 2px solid #7C7B7B;}
.box div{ margin: 10px 5px;}
.box label{ display: inline-block;width: 120px; text-align: right;}
.box input{  width: 250px;}
.box .buttons{ text-indent: 127px;}
</style>
</head>
<body>
<form name="clpaySubmit" method="post" action="submitRefund.do" target="_blank" >
	<div class="box">
		<div><label>产品编号：</label> <input name="productCode" value="${productCode}"></div>
		<div><label>业务编号：</label> <input name="businessNo" value=""></div>
		<div><label>原支付订单号：</label> <input name="payNo" value=""></div>
		<div><label>退款金额：</label> <input name="refundFee" value="0.01"></div>
		<div><label>退款原因：</label> <input name="refundReason" value="协商退款"></div>
		<div><label>Notify页面：</label> <input name="notifyUrl" value="${notifyUrl}"></div>
		<div class="buttons"><button type="submit">退款</button></div>
	<div>
</form>
</body>
</html>