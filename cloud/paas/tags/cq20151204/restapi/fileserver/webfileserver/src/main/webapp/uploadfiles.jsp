<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
<title>�ļ��ϴ�</title>
</head>
<body>
  <form enctype="multipart/form-data" action="imageUpload.do" method="post">
    <input type="text" name="productName"/>
    <input type="text" name="tenentId"/>
    <input type="text" name="authtoken"/>
	<input type="file" name="file1" /> <br />
	<input type="file" name="file2" /> <br />
	<input type="file" name="file3" /> <br />
	<input type="submit" value="SAVE" />
</form>
<a href="/download">下载</a>
</body>
</html>