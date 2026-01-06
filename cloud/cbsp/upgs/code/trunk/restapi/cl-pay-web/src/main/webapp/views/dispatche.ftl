<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>辰来支付平台</title>
</head>
<body>
<form name="dispatcheSubmit" method="${method!'post'}" action="${submitUrl!''}" >
	<#if fields?exists>
        <#list fields?keys as key> 
             <input type="hidden" name="${key}" value="${(fields[key])!''}">
        </#list>
    </#if>
</form>
<script>document.forms['dispatcheSubmit'].submit();</script>
</body>
</html>