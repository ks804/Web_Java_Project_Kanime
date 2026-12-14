<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 전체 댓글 초기화 화면 (관리자, CommentResetFormController가 보낸다) --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>전체 댓글 초기화 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [초기화]를 누르면 확인 창을 띄우고, [취소]를 누르면 보내지 않는다
		// (지울 댓글이 없으면 폼을 그리지 않으므로 resetForm이 없을 때는 이벤트를 달지 않는다)
		let resetForm = document.querySelector('#resetForm')

		if(resetForm != null) {
			resetForm.addEventListener('submit', function(e) {
				if(!confirm('정말 모든 댓글을 삭제하시겠습니까? 삭제하면 되돌릴 수 없습니다.')) {
					e.preventDefault()		// 폼을 보내지 않는다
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
		<div class="form-box">
			<h2>전체 댓글 초기화</h2>

			<c:choose>
				<%-- 지울 댓글이 없으면 안내만 보여 준다 --%>
				<c:when test="${ commentCount == 0 }">
					<p class="now-info">삭제할 댓글이 없습니다.</p>
				</c:when>

				<c:otherwise>
					<%-- 지금 지워질 개수를 보여 준다 (Controller가 센 값) --%>
					<p class="now-info">
						지금 댓글·답글 <strong>${ commentCount }개</strong>,
						좋아요/싫어요 <strong>${ likeCount }개</strong>가 있습니다.
					</p>

					<div class="warn-box">
						<strong>초기화하면 되돌릴 수 없습니다.</strong>
						<ul>
							<li>모든 애니의 댓글과 답글이 삭제됩니다.</li>
							<li>모든 좋아요/싫어요 기록이 삭제됩니다.</li>
							<li>회원 정보, 애니 정보, 공지는 그대로 남습니다.</li>
						</ul>
					</div>

					<%-- 보낼 값은 없고, 확인 창을 확인하면 post로 초기화를 요청한다 --%>
					<form id="resetForm" action="${pageContext.request.contextPath}/comment/reset.do" method="post">
						<button type="submit" class="btn-primary">초기화</button>
					</form>
				</c:otherwise>
			</c:choose>

			<p class="form-link">
				초기화하지 않으려면
				<a href="${pageContext.request.contextPath}/member/myInfo.do">내 정보로 돌아가기</a>
			</p>
		</div>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
