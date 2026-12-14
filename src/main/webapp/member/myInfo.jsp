<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>내 정보 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<h2 class="page-title">내 정보</h2>

		<%-- 프로필 카드 : 배너 + 프로필 사진 + 닉네임 (F-27, 다른 회원이 내 이름을 누르면 보는 프로필 화면과 같은 카드) --%>
		<jsp:include page="/include/profileCard.jsp" />

		<%-- [프로필 꾸미기]를 누르면 프로필 사진·배너를 바꾸는 화면으로 간다 --%>
		<p class="profile-edit">
			<a class="btn-small" href="${pageContext.request.contextPath}/member/profileEditForm.do">프로필 꾸미기</a>
		</p>

		<%-- 회원 정보 (비밀번호는 보여 주지 않는다) --%>
		<table class="info-table">
			<tr>
				<th>아이디</th>
				<td><c:out value="${ member.id }" /></td>
			</tr>
			<tr>
				<th>닉네임</th>
				<td>
					<c:out value="${ member.nickname }" />
					<%-- 누르면 닉네임 변경 화면으로 간다 (1주일에 한 번만 바꿀 수 있다) --%>
					<a class="btn-small" href="${pageContext.request.contextPath}/member/nicknameForm.do">닉네임 변경</a>
				</td>
			</tr>
			<tr>
				<th>가입일</th>
				<td>${ member.regDate }</td>
			</tr>
		</table>

		<%-- 최애 애니 (고른 순서대로 작은 포스터 카드) : [최애 애니 고르기]를 누르면 고르기 화면으로 간다 --%>
		<h3 class="sub-title">
			최애 애니 <span class="fav-count">${ favoriteCount } / 5</span>
			<a class="btn-small" href="${pageContext.request.contextPath}/favorite/form.do">최애 애니 고르기</a>
		</h3>

		<c:choose>
			<c:when test="${ empty favoriteList }">
				<p class="empty-msg">아직 고른 최애 애니가 없습니다.</p>
			</c:when>
			<c:otherwise>
				<div class="fav-grid">
					<c:forEach var="anime" items="${ favoriteList }">
						<%-- 카드를 누르면 그 애니의 상세 화면으로 간다 --%>
						<a class="fav-card" href="${pageContext.request.contextPath}/anime/detail.do?no=${ anime.no }">
							<div class="poster">
								<%-- 포스터 파일이 없으면 img를 숨겨서 'POSTER 2:3' 자리 표시가 보이게 한다 (애니 목록과 같다) --%>
								<img class="poster-img" src="${pageContext.request.contextPath}/images/<c:out value='${ anime.poster }' />"
								     alt="<c:out value='${ anime.title }' /> 포스터" onerror="this.style.display='none'">
								<div class="poster-placeholder">POSTER<br>2:3</div>
							</div>
							<div class="anime-title"><c:out value="${ anime.title }" /></div>
						</a>
					</c:forEach>
				</div>
			</c:otherwise>
		</c:choose>

		<h3 class="sub-title">내가 쓴 댓글</h3>

		<c:choose>
			<c:when test="${ empty commentList }">
				<p class="empty-msg">작성한 댓글이 없습니다.</p>
			</c:when>
			<c:otherwise>
				<ul class="my-comment-list">
					<c:forEach var="comment" items="${ commentList }">
						<li>
							<%-- 애니 제목을 누르면 그 애니의 상세 화면으로 간다 --%>
							<a class="anime-link" href="${pageContext.request.contextPath}/anime/detail.do?no=${ comment.animeNo }">
								<c:out value="${ comment.animeTitle }" />
							</a>
							<p class="comment-content"><c:out value="${ comment.content }" /></p>
							<%-- 싫어요 수는 1 이상일 때만 앞에 '-'를 붙인다 (기존 사이트와 같게) --%>
							<p class="comment-info">
								${ comment.regDate } · 좋아요 ${ comment.likeCnt } · 싫어요 ${ comment.dislikeCnt > 0 ? '-' : '' }${ comment.dislikeCnt }
							</p>
						</li>
					</c:forEach>
				</ul>
			</c:otherwise>
		</c:choose>

		<%-- 맨 아래 작은 링크 : 일반 회원은 '회원 탈퇴', 관리자는 '전체 댓글 초기화' --%>
		<%--   관리자는 탈퇴할 수 없고, 전체 댓글 초기화는 관리자만 쓸 수 있다 (누르면 서버에서도 다시 확인한다) --%>
		<c:choose>
			<c:when test="${ sessionScope.loginUser.role == 'A' }">
				<p class="withdraw-link">
					<a href="${pageContext.request.contextPath}/comment/resetForm.do">전체 댓글 초기화</a>
				</p>
			</c:when>
			<c:otherwise>
				<p class="withdraw-link">
					<a href="${pageContext.request.contextPath}/member/withdrawForm.do">회원 탈퇴</a>
				</p>
			</c:otherwise>
		</c:choose>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
