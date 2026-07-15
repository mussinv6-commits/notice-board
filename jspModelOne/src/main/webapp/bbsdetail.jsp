<%@page import="com.mbc.project.dto.MemberDto"%>
<%@page import="com.mbc.project.dao.BbsDao"%>
<%@page import="com.mbc.project.dto.BbsDto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    String sSeq = request.getParameter("seq");
    int seq = Integer.parseInt(sSeq);
    BbsDao dao = BbsDao.getInstance();
   
    dao.getReadcount(seq); // 조회수 증가
    BbsDto dto = dao.getBbs(seq); // 최신 조회수 가져오기
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
th{
	text-align: center;
	
}
td { 
  text-indent: 10px; 
  padding-left: 10px; 
}

</style>
</head>
<body>


	<h1>글보기</h1>

	<div align="center" >
		<table border="1" style="width: 500px;">
		<tr>
			<th width="80">ID</th>
			<td><%=dto.getId() %></td>
		</tr>
				<tr>
			<th width="80">조회수</th>
			<td><%=dto.getReadcount() %></td>
		</tr>
		<tr>
			<th width="80">작성일</th>
			<td><%=dto.getWdate() %></td>
		</tr>
		<tr>
			<th>제목</th>
			<td><%=dto.getTitle() %></td>
		</tr>
		<tr>
			<th>내용</th>
			<td style="height: 300px; vertical-align: top; white-space: pre-wrap;"><%=dto.getContent() %></td>
		</tr>
		</table>
		
		
		<br/>
		<button type="button" onclick="location.href='bbslist.jsp'">목록으로</button>
<%
MemberDto login = (MemberDto)session.getAttribute("login");
if(login.getId().equals(dto.getId())){
	%>
	<button type="button" onclick="location.href='bbsupdate.jsp?seq=<%=dto.getSeq() %>'">수정</button>
	<button type="button" onclick="location.href='bbsdel.jsp?seq=<%=dto.getSeq() %>'">삭제</button>
	<%
}
%>

<button type="button" onclick="answer(<%=dto.getSeq() %>)">답글작성</button>

</div>

<script type="text/javascript">
function answer(seq) {
	location.href = "bbsanswer.jsp?seq=" + seq;	
}


</script>

</body>
</html>

<!-- 
	// seq
	int seq = Integer.parseInt(request.getParmeter("seq"));
	 BbsDao dao = BbsDao.getInstance();
	 
	 // BbsDto
	     BbsDto dto = dao.getBbs(seq);
	 
	



 -->