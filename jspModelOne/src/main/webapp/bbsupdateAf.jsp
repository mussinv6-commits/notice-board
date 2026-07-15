<%@page import="com.mbc.project.dao.BbsDao"%>
<%@ page import="com.mbc.project.dto.BbsDto" %>
<%@ page import="com.mbc.project.dto.BbsDto" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
request.setCharacterEncoding("UTF-8");
%>
<%

    int seq = Integer.parseInt(request.getParameter("seq"));
	String title = request.getParameter("title");
	String content = request.getParameter("content");
	
	
	com.mbc.project.dao.BbsDao.getInstance().bbsupdate(seq, title, content);

	response.sendRedirect("bbslist.jsp");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

</body>
</html>