<%@page import="com.mbc.project.dto.MemberDto"%>
<%@page import="com.mbc.project.dao.MemberDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<% 
    String id = request.getParameter("id");
	String pw = request.getParameter("pw");

	
    MemberDao dao = MemberDao.getInstance();

    boolean isS = dao.login(id, pw); 
    if(isS){
        MemberDto dto = new MemberDto(id, pw, null, null, 0);
        session.setAttribute("login", dto);
 		 %>  
<script type="text/javascript">
alert('성공적으로 로그인되었습니다');
location.href = "bbslist.jsp";
</script>

<%
 	}else{

%>
<script type="text/javascript">
alert('다시 작성해주세요');
location.href = "login.jsp";
</script>
<%
 	}
%>