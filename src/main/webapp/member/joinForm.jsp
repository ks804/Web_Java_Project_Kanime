<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<div class="form-box">
			<h2>회원가입</h2>

			<%-- 입력 오류로 돌아오면 Controller가 담아 준 안내 문구를 보여 준다 --%>
			<c:if test="${ not empty errorMsg }">
				<p class="error-msg">${ errorMsg }</p>
			</c:if>

			<%-- 입력 오류로 돌아왔을 때는 입력했던 값(비밀번호 제외)을 param으로 다시 채운다 --%>
			<form action="${pageContext.request.contextPath}/member/join.do" method="post">
				<label for="id">아이디</label>
				<input type="text" id="id" name="id" maxlength="12" placeholder="영문·숫자 4~12자"
				       value="<c:out value='${ param.id }' />">

				<label for="password">비밀번호</label>
				<input type="password" id="password" name="password" maxlength="20" placeholder="4~20자">

				<label for="passwordCheck">비밀번호 확인</label>
				<input type="password" id="passwordCheck" name="passwordCheck" maxlength="20">

				<label for="nickname">닉네임</label>
				<input type="text" id="nickname" name="nickname" maxlength="12" placeholder="2~12자"
				       value="<c:out value='${ param.nickname }' />">

				<div class="consent-box">
					<strong>개인정보 수집·이용 동의</strong><br>
					1. 수집 항목 : 아이디, 비밀번호, 닉네임, 작성한 댓글<br>
					2. 이용 목적 : 회원 확인과 로그인, 댓글 서비스 제공<br>
					3. 보유 기간 : 회원 탈퇴 시 지체 없이 파기합니다.<br>
					4. 동의를 거부할 수 있으며, 거부하면 회원가입을 할 수 없습니다.
				</div>

				<label class="check-label">
					<input type="checkbox" name="agree" value="Y" ${ not empty param.agree ? 'checked' : '' }>
					개인정보 수집·이용에 동의합니다.
				</label>

				<button type="submit" class="btn-primary">가입하기</button>
			</form>
		</div>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
