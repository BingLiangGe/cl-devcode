<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>辰来支付-Java Demo</title>
</head>
<body>
<form name="clpaySubmit" method="post" action="queryPayResult.do" target="_blank" >
	<div class="box">
		<table border="1px;">
			<thead>
				<td>产品编号</td>
				<td>商品名称</td>
				<td>交易金额</td>
			</thead>
			<c:forEach items="${payListResult}" var="s">
				<tr>
					<td>${s.productCode}</td>
					<td>${s.subject }</td>
					<td>${s.totalFee }</td>
				</tr>			
			</c:forEach>
		</table>
	<div>
</form>
<script></script>
</body>
</html>