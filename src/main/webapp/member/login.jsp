<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 로그인 성공 알림을 띄우고 메인 화면(/)으로 이동한다 --%>
<%-- 메인 주소(/)는 index.jsp가 받는다. F-07부터는 index.jsp가 애니 목록으로 넘겨준다 --%>
<script>
	alert('로그인되었습니다.')
	location.href = '${pageContext.request.contextPath}/'
</script>
