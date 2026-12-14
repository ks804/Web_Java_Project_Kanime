<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 회원가입 완료 알림을 띄우고 로그인 화면으로 이동한다 --%>
<script>
	alert('회원가입이 완료되었습니다. 로그인해 주세요.')
	location.href = '${pageContext.request.contextPath}/member/loginForm.do'
</script>
