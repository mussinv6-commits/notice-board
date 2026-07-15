<%@page import="com.mbc.project.util.util"%>
<%@page import="com.mbc.project.dto.BbsDto"%>
<%@page import="java.util.List"%>
<%@page import="com.mbc.project.dao.BbsDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
String category = request.getParameter("category");
String keyword = request.getParameter("keyword");
if(category == null){
	category = "";
}
if(keyword == null){
	keyword = "";
}


String sPageNumber = request.getParameter("pageNumber");
// 페이지 넘버
int pageNumber = 0;
if(sPageNumber != null && sPageNumber.equals("") == false){ // 넘어온 값이 있을 때
	pageNumber = Integer.parseInt(sPageNumber);
}

BbsDao dao = BbsDao.getInstance();
//List<BbsDto> list = dao.getBbsList();
//List<BbsDto> list = dao.getBbsList(category, keyword);
List<BbsDto> list = dao.getBbsList(category, keyword, pageNumber);

// 글의 총수
int count = dao.getAllBbs(category, keyword);

// 페이지(수)를 계산	글10개당 -> 1페이지    14개 -> 2페이지	
int pageBbs = count / 10;
if((count % 10) > 0){
	pageBbs += 1;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>bbslist</title>

<style type="text/css">
.center{
	margin: auto;
	width: 1000px;
	text-align: center;
}
.title-container {
	position: relative;
	display: inline-block;
	cursor: pointer;
}
.balloon-box {
	display: none;
	position: absolute;
	bottom: 125%;
	left: 20px;
	background-color: #333333;
	color: #ffffff;
	padding: 8px 12px;
	border-radius: 6px;
	font-size: 12px;
	white-space: pre-wrap;
	width: 300px;
	z-index: 999;
	box-shadow: 0px 4px 8px rgba(0,0,0,0.2);
	text-align: left;
}
.balloon-box::after {
	content: "";
	position: absolute;
	top: 100%;
	left: 15px;
	border-width: 6px;
	border-style: solid;
	border-color: #333333 transparent transparent transparent;
}
.title-container:hover .balloon-box {
	display: block;
}
</style>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script type="text/javascript">
$(document).ready(function () {
   // let category = "<%=category %>";
   let select = document.getElementById("category");
   select.value = "<%=category %>";
   select.setAttribute("selected", "selected");
});
</script>

</head>
<body>

<h1>게시판</h1>

<div class="center">

<table border="1" style="background: linear-gradient(rgba(255, 255, 255, 0.3), rgba(255, 255, 255, 03)), url('./images/3.jpg') no-repeat; background-size: cover; background-position: center;">
<col width="70"/><col width="600"/><col width="100"/><col width="150"/>

<thead>
<tr >
	<th>번호</th><th>제목</th><th>조회수</th><th>작성자</th>
</tr>
</thead>

<tbody>
<%
if(list == null || list.size() == 0){
	%>
	<tr>
		<td colspan="4">작성된 글이 없습니다</td>
	</tr>
	<%
}else{
	for(int i = 0;i < list.size(); i++){	
		BbsDto dto = list.get(i);
		%>
		<tr>
			<td><%=i + 1 %></td>
			<td style="text-align: left">&nbsp;&nbsp;
				<div class="title-container">
					<% if(dto.getDel() == 0) { %>
						<a href="bbsdetail.jsp?seq=<%=dto.getSeq() %>" style="text-decoration: none; color: inherit;">
							<%=util.arrow(dto.getDepth()) %>
							<% if(dto.getDepth() > 0) { %>
								<span style="color: blue; font-size: 12px;">[<%=util.getParentOwner(dto.getRef()) %>님의 글 답글]</span>
							<% } %>
							<%=util.dot3(dto.getTitle()) %>
						</a>
						<% if(dto.getDepth() > 0) { %>
							<div class="balloon-box">
								<%=util.viewContent(dto.getDepth(), dto.getRef()) %>
							</div>
						<% } %>
					<% } else { %>
						<%=util.arrow(dto.getDepth()) %>
						<span style="color: #acacac; font-style: italic;">[삭제된 게시글입니다]</span>
					<% } %>
				</div>
			</td>
			<td><%=dto.getReadcount() %></td>
			<td><%=dto.getId() %></td>
		</tr>




		<%
	}
}
%>
</tbody>
</table>
<br/>
<%
	// 페이징
	for(int i = 0;i < pageBbs; i++){
		if(pageNumber == i){	// 현재 페이지		[1] [2] 3
			%>
			<span style="font-size: 15pt; color: blue;font-weight: bold;">
				<%=i + 1 %>
			</span>
			<%
		}else{					// 그외 페이지
			%>
			<a href="#none" title="<%=i + 1 %>페이지"	onclick="goPage(<%=i %>)"
				style="font-size: 15pt; color: #000;font-weight: bold;text-decoration: none;">
				[<%=i + 1 %>]
			</a>		
			<%
		}
	}
%>

<br/><br/>

<select id="category">	
	<option value="title">제목</option>
	<option value="content">내용</option>
	<option value="writer">작성자</option>
</select>

<input type="text" id="keyword" size="20" value="<%= keyword%>"/>

<button type="button" onclick="searchBtn()">검색</button>

<br/><br/>

<a href="bbswrite.jsp">글쓰기</a>

</div>

<script type="text/javascript">
function searchBtn() {
	let category = document.getElementById("category").value;
	let keyword = document.getElementById("keyword").value;
	
	//alert(category + " " + keyword);
	/*
	if(keyword.trim() === ""){
		alert('검색어를 입력해 주십시오');
		return;
	}*/
	
	location.href = "bbslist.jsp?category=" + category + "&keyword=" + keyword;	
}

function goPage( pageNum ) {
	let category = document.getElementById("category").value;
	let keyword = document.getElementById("keyword").value;

	location.href = "bbslist.jsp?category=" + category + "&keyword=" + keyword + "&pageNumber=" + pageNum;	
}

</script>

</body>
</html>
