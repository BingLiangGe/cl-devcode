<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>文件上传</title>
<style type="text/css">
#panel {
	height: 400px;
	width: 500px;
	margin-top: -200px;
	margin-left: -200px;
	position: absolute;
	left: 50%;
	top: 50%;
}

#subpanel {
	width: 500px;
	min-height: 50px;
	vertical-align: middle;
	padding: 50px 18px;
	overflow: hidden;
}
</style>
</head>
<body>
	<div id="panel">
		<div id="subpanel">
			<form enctype="multipart/form-data" action="fileUpload.do" method="post">
				<table>
					<tr>
						<td>选择上传文件：<input type="text" name="predent" id="puf" /> 
						<input type="button" value="浏览..." onclick="mc()" /> 
						<input type="file" name="uf" id="uploadfile" style="display: none" onchange="mm()" />
						</td>
						<td><label>产品：</label><select name="productCode"
							id="productCode">
								<option value="ESA">ESA</option>
								<option value="TSA">TSA</option>
								<option value="WSA">TSA</option>
								<option value="CTB">CTB</option>
						</select></td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: right;">
						<input type="submit" value="上传" /></td>
					</tr>
				</table>
			</form>
		</div>
	</div>
</body>
<script>
	$ = function(id) {
		return document.getElementById(id);
	}
	function mc() {
		var _i = $("uploadfile");
		_i.click();
	}
	function mm() {
		$("puf").value = $("uploadfile").value;
	}
</script>
</html>
