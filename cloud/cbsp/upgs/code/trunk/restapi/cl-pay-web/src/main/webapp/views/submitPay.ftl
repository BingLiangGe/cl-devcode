<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>辰来支付平台</title>
<style>
.box{width: 500px;margin: 10px auto;border: 2px solid #7C7B7B;}
.box div{ margin: 10px 5px;}
.box input{  width: 250px;}
.box .buttons{ text-indent: 87px;}
</style>
</head>
<body>
<form name="clpaySubmit" method="post" action="toPay.do" target="_blank" >
	<input type="hidden" name="sign" value="aabdeee">
	<div class="box">
		<!-- <div><label>支付编号：</label> <input name="payNo" value="Z00001"></div> -->
		<div><label>业务编号：</label> <input name="businessNo" value="B00001"></div>
		<div><label>产品编号：</label> <input name="productCode" value="DMS"></div>
		<div><label>商品名称：</label> <input name="subject" value="iPhone6s Plus"></div>
		<div><label>商品描述：</label> <input name="body" value="Apple iPhone6s Plus"></div>
		<div><label>商品金额：</label> <input name="totalFee" value="0.01"></div>
		<div><label>商品描述：</label> <input name="notifyUrl" value="${notifyUrl!''}"></div>
		<div><label>商品金额：</label> <input name="returnUrl" value="${returnUrl!''}"></div>
		<div class="buttons"><button type="submit">支付</button></div>
	<div>
</form>
<script>//document.forms['clpaySubmit'].submit();</script>
</body>
</html>