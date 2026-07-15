<%@page import="com.mbc.project.dao.BbsDao"%>
<%@ page import="com.mbc.project.dto.BbsDto" %>
<%@ page import="com.mbc.project.dto.BbsDto" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%
int seq = Integer.parseInt(request.getParameter("seq"));

com.mbc.project.dao.BbsDao dao = com.mbc.project.dao.BbsDao.getInstance();
dao.bbsdel(seq);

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