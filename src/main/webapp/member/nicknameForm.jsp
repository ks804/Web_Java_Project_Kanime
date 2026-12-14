<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 닉네임 변경 화면 (MemberNicknameFormController가 보낸다, 입력 오류면 MemberNicknameController가 다시 보낸다) --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>닉네임 변경 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<div class="form-box">
			<h2>닉네임 변경</h2>

			<%-- 지금 닉네임은 세션에 저장된 로그인 정보에서 꺼낸다 (사용자가 입력한 값이라 c:out으로 출력) --%>
			<p class="now-info">지금 닉네임 : <strong><c:out value="${ sessionScope.loginUser.nickname }" /></strong></p>

			<%-- 입력 오류로 돌아오면 Controller가 담아 준 안내 문구를 보여 준다 --%>
			<c:if test="${ not empty errorMsg }">
				<p class="error-msg">${ errorMsg }</p>
			</c:if>

			<%-- 입력 오류로 돌아왔을 때는 입력했던 닉네임을 param으로 다시 채운다 --%>
			<form action="${pageContext.request.contextPath}/member/nickname.do" method="post">
				<label for="nickname">새 닉네임 <span class="form-hint">2~12자, 1주일에 한 번만 바꿀 수 있습니다</span></label>
				<input type="text" id="nickname" name="nickname" maxlength="12" placeholder="2~12자"
				       value="<c:out value='${ param.nickname }' />">

				<button type="submit" class="btn-primary">변경하기</button>
			</form>

			<p class="form-link">
				바꾸지 않으려면
				<a href="${pageContext.request.contextPath}/member/myInfo.do">내 정보로 돌아가기</a>
			</p>
		</div>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
