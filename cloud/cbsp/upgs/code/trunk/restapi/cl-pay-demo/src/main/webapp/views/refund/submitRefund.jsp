<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>辰来支付-Java Demo</title>
</head>
<body>
<form name="clpaySubmit" method="post" action="${CL_REFUND_URL}" >
<input type="hidden" name="sign" value="${sign}">
<input type="hidden" name="refundNo" value="${refundNo}">
</form>
<script>document.forms['clpaySubmit'].submit();</script>
</body>
</html>