<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>최애 애니 고르기 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<%-- 왼쪽 제목, 오른쪽 [내 정보로] --%>
		<div class="anime-top">
			<h2 class="page-title">최애 애니 고르기</h2>
			<div class="anime-btns">
				<a href="${pageContext.request.contextPath}/member/myInfo.do">내 정보로</a>
			</div>
		</div>

		<p class="fav-guide">좋아하는 애니를 3~5개 골라 보세요. 고른 애니는 내 정보 화면에 고른 순서대로 보입니다. (최대 5개)</p>

		<%-- 1. 지금 고른 최애 애니 (고른 순서대로) : 카드 아래 [빼기]를 누르면 바로 빠진다 --%>
		<h3 class="sub-title">내 최애 애니 <span class="fav-count">${ favoriteCount } / 5</span></h3>

		<c:choose>
			<c:when test="${ empty favoriteList }">
				<p class="empty-msg">아직 고른 최애 애니가 없습니다. 아래에서 제목을 검색해 골라 보세요.</p>
			</c:when>
			<c:otherwise>
				<div class="fav-grid">
					<c:forEach var="anime" items="${ favoriteList }">
						<div class="fav-card">
							<%-- 포스터와 제목을 누르면 그 애니의 상세 화면으로 간다 --%>
							<a href="${pageContext.request.contextPath}/anime/detail.do?no=${ anime.no }">
								<div class="poster">
									<%-- 포스터 파일이 없으면 img를 숨겨서 'POSTER 2:3' 자리 표시가 보이게 한다 (애니 목록과 같다) --%>
									<img class="poster-img" src="${pageContext.request.contextPath}/images/<c:out value='${ anime.poster }' />"
									     alt="<c:out value='${ anime.title }' /> 포스터" onerror="this.style.display='none'">
									<div class="poster-placeholder">POSTER<br>2:3</div>
								</div>
								<div class="anime-title"><c:out value="${ anime.title }" /></div>
							</a>
							<%-- [빼기] : post로 보낸다. 보던 검색 결과가 그대로 보이게 검색어도 같이 보낸다 --%>
							<form action="${pageContext.request.contextPath}/favorite/delete.do" method="post">
								<input type="hidden" name="animeNo" value="${ anime.no }">
								<input type="hidden" name="keyword" value="<c:out value='${ keyword }' />">
								<button type="submit" class="btn-fav">빼기</button>
							</form>
						</div>
					</c:forEach>
				</div>
			</c:otherwise>
		</c:choose>

		<%-- 2. 애니 찾기 : [검색]을 누르면 같은 화면(form.do)으로 검색어를 보낸다 (get 방식) --%>
		<h3 class="sub-title">애니 찾기</h3>

		<form class="search-form" action="${pageContext.request.contextPath}/favorite/form.do" method="get">
			<input type="text" name="keyword" placeholder="애니 제목으로 검색 (예: 귀멸)"
			       value="<c:out value='${ keyword }' />">
			<button type="submit" class="btn-search">검색</button>
		</form>

		<%-- 5개를 다 골랐으면 안내 (그래도 [추가]를 누르면 서버가 다시 확인하고 알림을 띄운다) --%>
		<c:if test="${ favoriteCount >= 5 }">
			<p class="fav-guide">5개를 모두 골랐습니다. 다른 애니를 넣으려면 위에서 하나를 뺀 뒤 추가해 주세요.</p>
		</c:if>

		<%-- 3. 검색 결과 : 검색어가 있을 때만 보여 준다 --%>
		<c:if test="${ not empty keyword }">
			<c:choose>
				<c:when test="${ empty searchList }">
					<p class="empty-msg">검색 결과가 없습니다.</p>
				</c:when>
				<c:otherwise>
					<div class="fav-grid">
						<c:forEach var="anime" items="${ searchList }">
							<div class="fav-card">
								<a href="${pageContext.request.contextPath}/anime/detail.do?no=${ anime.no }">
									<div class="poster">
										<img class="poster-img" src="${pageContext.request.contextPath}/images/<c:out value='${ anime.poster }' />"
										     alt="<c:out value='${ anime.title }' /> 포스터" onerror="this.style.display='none'">
										<div class="poster-placeholder">POSTER<br>2:3</div>
									</div>
									<div class="anime-title"><c:out value="${ anime.title }" /></div>
									<div class="anime-grade">${ anime.grade }</div>
								</a>
								<%-- 이미 고른 애니는 [추가] 대신 '고름'을 보여 준다 (favoriteMap[애니 번호]가 비어 있지 않으면 고른 애니) --%>
								<c:choose>
									<c:when test="${ not empty favoriteMap[anime.no] }">
										<p class="fav-done">고름</p>
									</c:when>
									<c:otherwise>
										<form action="${pageContext.request.contextPath}/favorite/add.do" method="post">
											<input type="hidden" name="animeNo" value="${ anime.no }">
											<input type="hidden" name="keyword" value="<c:out value='${ keyword }' />">
											<button type="submit" class="btn-fav">추가</button>
										</form>
									</c:otherwise>
								</c:choose>
							</div>
						</c:forEach>
					</div>
				</c:otherwise>
			</c:choose>
		</c:if>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
