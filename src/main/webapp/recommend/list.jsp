<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>추천 게시판 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<%-- 왼쪽 제목, 오른쪽 [글쓰기] (로그인하지 않고 누르면 DispatcherServlet이 '로그인이 필요합니다' 안내 후 로그인 화면으로 보낸다) --%>
		<div class="notice-top">
			<h2 class="page-title">추천 게시판</h2>
			<div class="notice-btns">
				<a href="${pageContext.request.contextPath}/recommend/writeForm.do">글쓰기</a>
			</div>
		</div>

		<c:choose>
			<c:when test="${ empty recommendList }">
				<p class="empty-msg">등록된 추천 글이 없습니다.</p>
			</c:when>
			<c:otherwise>
				<%-- 목록에는 제목만 보여 준다 (내용과 사진은 제목을 누르면 나오는 내용 화면에서 본다) --%>
				<table class="notice-table">
					<tr>
						<th width="10%">번호</th>
						<th>제목</th>
						<th width="18%">작성자</th>
						<th width="18%">작성일</th>
					</tr>
					<c:forEach var="recommend" items="${ recommendList }">
						<tr>
							<td>${ recommend.no }</td>
							<td class="notice-title">
								<%-- 제목을 누르면 그 글의 내용 화면으로 간다 (지금 페이지도 같이 보내서 [목록]을 누르면 이 페이지로 돌아온다) --%>
								<a href="${pageContext.request.contextPath}/recommend/detail.do?no=${ recommend.no }&page=${ currentPage }">
									<c:out value="${ recommend.title }" />
								</a>
								<%-- 사진이 있는 글이면 제목 옆에 '· 사진' --%>
								<c:if test="${ not empty recommend.photo }">
									<span class="notice-mod">· 사진</span>
								</c:if>
							</td>
							<%-- 작성자 : 관리자는 닉네임 대신 '관리자' (누를 수 없다, 닉네임은 사용자가 입력한 값이라 c:out으로 출력) --%>
							<%--   일반 회원은 닉네임을 누르면 그 회원의 간이 프로필로 간다 (F-27, 애니 상세의 댓글 작성자와 같다) --%>
							<td>
								<c:choose>
									<c:when test="${ recommend.role == 'A' }">관리자</c:when>
									<c:otherwise>
										<c:url var="profileUrl" value="/member/profile.do">
											<c:param name="nickname" value="${ recommend.nickname }" />
										</c:url>
										<a class="writer-link" href="${ profileUrl }"><c:out value="${ recommend.nickname }" /></a>
									</c:otherwise>
								</c:choose>
							</td>
							<td>${ recommend.regDate }</td>
						</tr>
					</c:forEach>
				</table>

				<%-- 페이지 번호 (10개씩) : 한 페이지뿐이면 보여 주지 않는다. 지금 페이지에는 on 클래스를 붙여 빨간색으로 --%>
				<c:if test="${ totalPage > 1 }">
					<div class="page-nav">
						<c:forEach var="i" begin="1" end="${ totalPage }">
							<a class="${ i == currentPage ? 'on' : '' }"
							   href="${pageContext.request.contextPath}/recommend/list.do?page=${ i }">${ i }</a>
						</c:forEach>
					</div>
				</c:if>
			</c:otherwise>
		</c:choose>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
