<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 최애 애니를 추가할 수 없을 때 알림 (FavoriteAddController가 보낸다) --%>
<%-- 없는 애니, 이미 고른 애니, 이미 5개를 고른 경우 → 안내 문구(msg)를 알림으로 띄우고 고르기 화면(url)으로 돌아간다 --%>
<%-- msg는 Controller가 정한 문구이고, url의 검색어는 URLEncoder로 바꾼 값이라 따옴표가 들어가지 않는다 --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 (뒤로 가기를 눌러도 추가 요청을 다시 보내지 않게) --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}${ url }')
</script>
