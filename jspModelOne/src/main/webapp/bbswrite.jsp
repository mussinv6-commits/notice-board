<%@page import="com.mbc.project.dto.MemberDto"%>
<%@page import="java.lang.reflect.Member"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
    MemberDto login = (MemberDto)session.getAttribute("login");
    if(login == null){
    	%>
    	<script>
    	alert('login해 주십시오');
    	location.href = "login.jsp";
    	</script>
    	<% 
    }
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
.center {
	margin: auto;
	width: 1000px;
	text-align: center;
}
table {
    border-collapse: collapse;
    border: 2px solid black;
}
.button-box {
    text-align: center;
    width: 450px; 
    margin-top: 10px; 
}
table textarea {
		 border: 1px solid #ccc; 
		 border-radius: 10px; 
		 padding: 10px; 
		 font-size: 14px;
         line-height: 1.6;
 
}


</style>
</head>
<body>
	<h1>글쓰기</h1>

	<div align="center">
	<form action="bbswriteAf.jsp" method="post">
		<table border="1">
		<tr>
			<td>ID</td>
			<td><input type="text" name="id"  value="<%=login.getId() %>" style="width: 95%; box-sizing: border-box;margin-left: 5px;"readonly="readonly"/>
			</td>
		</tr>
			<tr>
			<td>제목</td>
			<td><input type="text" name="title" style="width: 95%; box-sizing: border-box; margin-left: 5px;" />
			</td>
		</tr>
			<tr>
			<td>내용</td>
			<td>
			<textarea rows="15" cols="50" name="content" placeholder="내용을 기입"></textarea>
			</td>
		</tr>
		</table>
		</div>
		<div class="button-box"  style="width: 950px; margin-top: 10px;">
		<button type="submit" value="작성완료" >작성 완료</button>&nbsp;&nbsp;&nbsp;
		<button type="button" onclick="location.href='bbslist.jsp'">작성 취소</button>
		</div>
		</form>
		
		<!-- id, title, content
		
	   <div align="center">
	     <form action="bbswrtiteAf.jsp" method="post">
		<table border="1">
		<col width="200"/><col width="400"/>
		<tr>
			<th>ID</th>
			<td>
				<input type="text" name="id" size="50px" value="<%=login.getId() %> readonly="readonly"/>
			</td>
			</tr>
		<tr>
			<th>제목</th>
			<td>
				<input type="text" name="title" size="50px"/>
			</td>
		</tr>
		<tr>
			<th>내용</th>
			<td>
				<textarea rows="20" cols="50px" name="content" placeholder="내용을 기입"></textarea>
				
			</td>
		</tr>
		
		
		 -->
</body>
</html>