<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 간이 프로필 화면 (F-27) : 작성자 이름을 누르면 MemberProfileController가 보낸다 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>프로필 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [뒤로 가기]를 누르면 작성자 이름을 눌렀던 화면(애니 상세, 추천 게시판)으로 돌아간다
		let backBtn = document.querySelector('#backBtn')

		backBtn.addEventListener('click', function() {
			history.back()
		})
	})
</script>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<button type="button" id="backBtn" class="btn-back">← 뒤로 가기</button>

		<%-- 배너 + 프로필 사진 + 닉네임 (내 정보 화면과 같은 카드) --%>
		<jsp:include page="/include/profileCard.jsp" />

		<%-- 그 회원의 최애 애니 (고른 순서대로 작은 포스터 카드, 내 정보 화면과 같은 모양) --%>
		<h3 class="sub-title"><c:out value="${ member.nickname }" />님의 최애 애니</h3>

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
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
