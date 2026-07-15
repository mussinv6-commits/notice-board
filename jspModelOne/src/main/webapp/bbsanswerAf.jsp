<%@page import="com.mbc.project.dto.BbsDto"%>
<%@page import="com.mbc.project.dao.BbsDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
	request.setCharacterEncoding("UTF-8");
%>

<%
	int seq = Integer.parseInt(request.getParameter("seq"));
	
	String id = request.getParameter("id");
	String title = request.getParameter("title");
	String content = request.getParameter("content");
	
	BbsDao dao = BbsDao.getInstance();
	// update -> ref번호가 같고 step이 큰 클들은 step을 +1을 해준다
	dao.answerUpdate(seq);
	
	// insert -> step을 +1, depth를 +1 로 처리
	boolean isS = dao.answerInsert(seq, new BbsDto(id, title, content));
	if(isS){
		%>
		
		<script>
		alert("답글입력 성공");
		location.href = "bbslist.jsp";
		</script>
		<%
	}else{
		%>
		
		<script>
		alert("답글 입력 실패");
		location.href = "bbsanswer.jsp?seq=" + <%=seq %>;		
		</script>
		<% 
	}
	%>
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