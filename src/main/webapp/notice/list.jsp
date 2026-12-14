<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>공지 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<%-- 왼쪽 제목, 오른쪽 [공지 작성] (관리자에게만 보인다. 누르면 서버에서도 관리자인지 다시 확인한다) --%>
		<div class="notice-top">
			<h2 class="page-title">공지</h2>
			<c:if test="${ sessionScope.loginUser.role == 'A' }">
				<div class="notice-btns">
					<a href="${pageContext.request.contextPath}/notice/writeForm.do">공지 작성</a>
				</div>
			</c:if>
		</div>

		<c:choose>
			<c:when test="${ empty noticeList }">
				<p class="empty-msg">등록된 공지가 없습니다.</p>
			</c:when>
			<c:otherwise>
				<table class="notice-table">
					<tr>
						<th width="10%">번호</th>
						<th>제목</th>
						<th width="20%">작성일</th>
					</tr>
					<c:forEach var="notice" items="${ noticeList }">
						<tr>
							<td>${ notice.no }</td>
							<td class="notice-title">
								<%-- 제목을 누르면 그 공지의 내용 화면으로 간다 --%>
								<a href="${pageContext.request.contextPath}/notice/detail.do?no=${ notice.no }">
									<c:out value="${ notice.title }" />
								</a>
								<%-- 수정일이 있으면 수정한 공지다 --%>
								<c:if test="${ not empty notice.modDate }">
									<span class="notice-mod">· 수정됨</span>
								</c:if>
							</td>
							<td>${ notice.regDate }</td>
						</tr>
					</c:forEach>
				</table>
			</c:otherwise>
		</c:choose>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
