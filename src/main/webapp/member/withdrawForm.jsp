<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 회원 탈퇴 화면 (MemberWithdrawFormController가 보낸다, 문구를 잘못 입력하면 MemberWithdrawController가 다시 보낸다) --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 탈퇴 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [탈퇴하기]를 누르면, '삭제하겠습니다'를 맞게 입력했을 때만 확인 창을 한 번 더 띄운다
		// [취소]를 누르면 보내지 않는다
		// (문구가 틀리면 그대로 보내고, 서버가 안내 문구와 함께 이 화면으로 돌려보낸다)
		let withdrawForm = document.querySelector('#withdrawForm')
		let confirmText = document.querySelector('#confirmText')

		withdrawForm.addEventListener('submit', function(e) {
			if(confirmText.value == '삭제하겠습니다') {
				if(!confirm('정말 탈퇴하시겠습니까? 탈퇴하면 되돌릴 수 없습니다.')) {
					e.preventDefault()		// 폼을 보내지 않는다
				}
			}
		})
	})
</script>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<div class="form-box">
			<h2>회원 탈퇴</h2>

			<%-- 탈퇴할 계정은 세션에 저장된 로그인 정보에서 꺼낸다 (닉네임은 사용자가 입력한 값이라 c:out으로 출력) --%>
			<p class="now-info">
				탈퇴할 계정 : <strong><c:out value="${ sessionScope.loginUser.nickname }" /></strong>
				(<c:out value="${ sessionScope.loginUser.id }" />)
			</p>

			<%-- 탈퇴하면 지워지는 것 안내 --%>
			<div class="warn-box">
				<strong>탈퇴하면 되돌릴 수 없습니다.</strong>
				<ul>
					<li>회원 정보(아이디, 닉네임)가 삭제됩니다.</li>
					<li>내가 쓴 댓글과 답글이 모두 삭제됩니다.</li>
					<li>내 댓글에 달린 다른 회원의 답글도 함께 삭제됩니다.</li>
					<li>내가 누른 좋아요/싫어요 기록도 삭제됩니다.</li>
					<li>내가 고른 최애 애니도 삭제됩니다.</li>
					<li>내가 쓴 추천 게시판 글과 사진도 삭제됩니다.</li>
					<li>내가 받은 알림도 삭제됩니다.</li>
					<li>프로필 사진과 배너 사진도 삭제됩니다.</li>
				</ul>
			</div>

			<%-- 문구를 잘못 입력해서 돌아오면 Controller가 담아 준 안내 문구를 보여 준다 --%>
			<c:if test="${ not empty errorMsg }">
				<p class="error-msg">${ errorMsg }</p>
			</c:if>

			<%-- 잘못 입력해서 돌아왔을 때는 입력했던 값을 param으로 다시 채운다 --%>
			<form id="withdrawForm" action="${pageContext.request.contextPath}/member/withdraw.do" method="post">
				<label for="confirmText">아래 칸에 <strong>삭제하겠습니다</strong>를 정확히 입력해 주세요</label>
				<input type="text" id="confirmText" name="confirmText" maxlength="20" autocomplete="off"
				       value="<c:out value='${ param.confirmText }' />">

				<button type="submit" class="btn-primary">탈퇴하기</button>
			</form>

			<p class="form-link">
				탈퇴하지 않으려면
				<a href="${pageContext.request.contextPath}/member/myInfo.do">내 정보로 돌아가기</a>
			</p>
		</div>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
