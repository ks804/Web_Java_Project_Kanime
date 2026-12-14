<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 추천 글을 찾을 수 없거나 수정·삭제 권한이 없을 때 (Recommend...Controller들이 보낸다) --%>
<%-- 안내 문구(msg)를 알림으로 띄우고, Controller가 정한 주소(url)로 이동한다 --%>
<%--   글이 없음 → 목록("/recommend/list.do") / 권한 없음 → 보던 글("/recommend/detail.do?no=번호") --%>
<%-- msg와 url은 Controller가 정한 값이다 (사용자가 입력한 값이 아니다) --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}${ url }')
</script>
