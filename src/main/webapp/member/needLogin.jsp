<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 로그인이 필요한 기능을 로그인하지 않고 요청했을 때 (DispatcherServlet이 보낸다) --%>
<%-- 안내 후 로그인 화면으로 이동한다 --%>
<script>
	alert('로그인이 필요합니다.')
	location.href = '${pageContext.request.contextPath}/member/loginForm.do'
</script>
