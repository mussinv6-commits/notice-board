<%@page import="com.mbc.project.dto.MemberDto"%>
<%@page import="com.mbc.project.dao.MemberDao"%>
<%@page import="com.mbc.project.dto.BbsDto"%>
<%@page import="com.mbc.project.dao.BbsDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
int seq = Integer.parseInt(request.getParameter("seq"));

BbsDao dao = BbsDao.getInstance();
BbsDto dto = dao.getBbs(seq);
%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<div align="center">

		<h1>글 수정</h1>
		<form action="bbsupdateAf.jsp" method="post">
			<input type="hidden" name="seq" value="<%=seq%>" />

			<table border="1" style="width: 500px;">
				<colgroup>
					<col width="100px" />
					<col width="400px" />
				</colgroup>

				<tr>
					<th>작성자</th>
					<td><%=dto.getId()%></td>
				</tr>

				<tr>
					<th>작성일</th>
					<td><%=dto.getWdate()%></td>
				</tr>

				<tr>
					<th>조회수</th>
					<td><%=dto.getReadcount()%></td>
				</tr>

				<tr>
					<th>제목</th>
					<td><input type="text" name="title"
						value="<%=dto.getTitle()%>"
						style="width: 100%; box-sizing: border-box;" /></td>
				</tr>
				<tr>
					<th>내용</th>
					<td><textarea rows="25" name="content" 
							style="width: 100%; box-sizing: border-box; resize: none;"><%=dto.getContent()%></textarea></td>
				</tr>

			</table>
		
			<button type="submit" style="margin-top: 10px">수정 완료</button>&nbsp;&nbsp;&nbsp;
			<button type="button"onclick="location.href='bbsdetail.jsp?seq=<%=seq%>'"style="margin-top: 10px">수정 취소</button>
			</form>
			</div>
</body>
</html>