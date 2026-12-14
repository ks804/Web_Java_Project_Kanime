<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<div class="form-box">
			<h2>로그인</h2>

			<%-- 로그인에 실패하면 Controller가 담아 준 안내 문구를 보여 준다 --%>
			<c:if test="${ not empty errorMsg }">
				<p class="error-msg">${ errorMsg }</p>
			</c:if>

			<%-- 실패해서 돌아왔을 때는 입력했던 아이디를 다시 채운다 (비밀번호는 비운다) --%>
			<form action="${pageContext.request.contextPath}/member/login.do" method="post">
				<label for="id">아이디</label>
				<input type="text" id="id" name="id" maxlength="12"
				       value="<c:out value='${ param.id }' />">

				<label for="password">비밀번호</label>
				<input type="password" id="password" name="password" maxlength="20">

				<button type="submit" class="btn-primary">로그인</button>
			</form>

			<p class="form-link">
				아직 회원이 아니신가요?
				<a href="${pageContext.request.contextPath}/member/joinForm.do">회원가입</a>
			</p>
		</div>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
