<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<%-- 왼쪽 제목, 오른쪽 [애니 등록] (관리자에게만 보인다. 누르면 서버에서도 관리자인지 다시 확인한다) --%>
		<div class="anime-top">
			<h2 class="page-title">애니 목록</h2>
			<c:if test="${ sessionScope.loginUser.role == 'A' }">
				<div class="anime-btns">
					<a href="${pageContext.request.contextPath}/anime/writeForm.do">애니 등록</a>
				</div>
			</c:if>
		</div>

		<%-- 검색·필터 : [검색]을 누르면 같은 목록 주소(list.do)로 조건을 보낸다 (get 방식이라 주소창에 조건이 보인다) --%>
		<%-- 입력했던 값은 param으로 다시 채운다. 상단 Kanime 로고를 누르면 조건 없는 list.do로 가서 초기화된다 --%>
		<form class="search-form" action="${pageContext.request.contextPath}/anime/list.do" method="get">
			<input type="text" name="keyword" placeholder="제목이나 장르로 검색 (예: 로맨스)"
			       value="<c:out value='${ param.keyword }' />">

			<select name="genre">
				<option value="">장르 전체</option>
				<c:forEach var="genre" items="${ genreList }">
					<option value="${ genre }" ${ param.genre == genre ? 'selected' : '' }>${ genre }</option>
				</c:forEach>
			</select>

			<select name="grade">
				<option value="">등급 전체</option>
				<c:forEach var="grade" items="${ gradeList }">
					<option value="${ grade }" ${ param.grade == grade ? 'selected' : '' }>${ grade }</option>
				</c:forEach>
			</select>

			<button type="submit" class="btn-search">검색</button>
		</form>

		<%-- 보여 줄 애니가 없을 때 : 조건을 넣고 검색했으면 '검색 결과가 없습니다', 아니면 '등록된 애니가 없습니다' --%>
		<c:if test="${ empty animeList }">
			<c:choose>
				<c:when test="${ empty param.keyword and empty param.genre and empty param.grade }">
					<p class="empty-msg">등록된 애니가 없습니다.</p>
				</c:when>
				<c:otherwise>
					<p class="empty-msg">검색 결과가 없습니다.</p>
				</c:otherwise>
			</c:choose>
		</c:if>

		<div class="anime-grid">
			<c:forEach var="anime" items="${ animeList }">
				<%-- 카드를 누르면 그 애니의 상세 화면으로 간다 --%>
				<a class="anime-card" href="${pageContext.request.contextPath}/anime/detail.do?no=${ anime.no }">
					<div class="poster">
						<%-- 포스터 파일이 없으면 img를 숨겨서, 뒤에 있는 'POSTER 2:3' 자리 표시가 보이게 한다 --%>
						<%-- (이미지 오류는 화면이 다 그려지기 전에도 날 수 있어서 onerror를 img에 직접 단다) --%>
						<img class="poster-img" src="${pageContext.request.contextPath}/images/<c:out value='${ anime.poster }' />"
						     alt="<c:out value='${ anime.title }' /> 포스터" onerror="this.style.display='none'">
						<div class="poster-placeholder">POSTER<br>2:3</div>
					</div>

					<%-- 제목 옆 괄호 안 숫자가 댓글 수 (기존 사이트와 같은 모양) --%>
					<div class="anime-title">
						<c:out value="${ anime.title }" />
						<span class="comment-count" title="댓글 수">(${ anime.commentCnt })</span>
					</div>
					<div class="anime-grade">${ anime.grade }</div>
				</a>
			</c:forEach>
		</div>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
