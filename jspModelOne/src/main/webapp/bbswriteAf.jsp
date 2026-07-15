<%@page import="com.mbc.project.dao.BbsDao"%>
<%@ page import="com.mbc.project.dto.BbsDto" %>
<%@ page import="com.mbc.project.dto.BbsDto" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%
 request.setCharacterEncoding("UTF-8");
 %>
 <%
 
 // id, title, content

  	String id = request.getParameter("id");
 	String title = request.getParameter("title");
 	String content = request.getParameter("content");
 
// System.out.println(id+ " " + title + " " + content);
 
 // db접속 추가 dao -> bbswrite (Bbsdto)
 	BbsDao dao = BbsDao.getInstance();
	boolean isS = dao.bbswrite(new BbsDto(id, title, content));
	if(isS) {
		%>
		
		<script>
		alert('글작성에 성공했습니다');
		location.href = "bbslist.jsp";
		</script>
		<%

	} else {
%>
		<script>
			alert('다시 작성해~~~');
			location.href = "bbswrite.jsp";
		</script>
<%
	}


 
 // 작성되었습니다
 	// -> bbslist
 	
 // 작성되지 않았습니다 	
 
 
 %>