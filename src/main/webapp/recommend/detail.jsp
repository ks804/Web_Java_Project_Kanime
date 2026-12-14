<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>추천 게시판 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [목록]을 누르면 보던 목록 페이지로 간다
		let listBtn = document.querySelector('#listBtn')

		listBtn.addEventListener('click', function() {
			location.href = '${pageContext.request.contextPath}/recommend/list.do?page=${ page }'
		})

		// [삭제]를 누르면 확인 창을 띄우고, [확인]을 누를 때만 삭제한다
		// (작성자·관리자가 아니면 버튼이 없으므로, 버튼이 있을 때만 이벤트를 단다)
		let deleteBtn = document.querySelector('#deleteBtn')

		if(deleteBtn != null) {
			deleteBtn.addEventListener('click', function() {
				if(confirm('추천 글을 삭제하시겠습니까?')) {
					location.href = '${pageContext.request.contextPath}/recommend/delete.do?no=${ recommend.no }'
				}
			})
		}
	})
</script>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<%-- 왼쪽 [목록], 오른쪽 [수정][삭제] (작성자 본인과 관리자에게만 보인다. 누르면 서버에서도 다시 확인한다) --%>
		<div class="notice-top">
			<button type="button" id="listBtn" class="btn-back">목록</button>
			<c:if test="${ canEdit }">
				<div class="notice-btns">
					<a href="${pageContext.request.contextPath}/recommend/updateForm.do?no=${ recommend.no }">수정</a>
					<button type="button" id="deleteBtn">삭제</button>
				</div>
			</c:if>
		</div>

		<%-- 제목·내용·닉네임은 회원이 입력한 값이라 c:out으로 출력 --%>
		<h2 class="page-title"><c:out value="${ recommend.title }" /></h2>

		<%-- 작성자(관리자는 '관리자') · 작성일. 수정일이 있으면 '· 수정됨'을 붙인다 --%>
		<%--   일반 회원 작성자는 닉네임을 누르면 그 회원의 간이 프로필로 간다 (F-27, 애니 상세의 댓글 작성자와 같다) --%>
		<p class="notice-info">
			<c:choose>
				<c:when test="${ recommend.role == 'A' }">관리자</c:when>
				<c:otherwise>
					<c:url var="profileUrl" value="/member/profile.do">
						<c:param name="nickname" value="${ recommend.nickname }" />
					</c:url>
					<a class="writer-link" href="${ profileUrl }"><c:out value="${ recommend.nickname }" /></a>
				</c:otherwise>
			</c:choose>
			· ${ recommend.regDate }
			<c:if test="${ not empty recommend.modDate }">· 수정됨</c:if>
		</p>

		<%-- 사진이 있으면 내용 위에 보여 준다 (사진 파일은 upload 폴더에 있다) --%>
		<%-- 파일이 없어졌으면(서버를 Clean한 경우 등) 깨진 그림 대신 img를 숨긴다 --%>
		<c:if test="${ not empty recommend.photo }">
			<div class="recommend-photo">
				<img src="${pageContext.request.contextPath}/upload/<c:out value='${ recommend.photo }' />"
				     alt="추천 사진" onerror="this.style.display='none'">
			</div>
		</c:if>

		<p class="notice-content"><c:out value="${ recommend.content }" /></p>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
