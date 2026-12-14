<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 관리자가 아닌 회원이 애니 등록·수정을 요청했을 때 (AnimeWriteForm·AnimeWrite·AnimeUpdateForm·AnimeUpdateController가 보낸다) --%>
<%-- 안내 문구(msg)를 알림으로 띄우고 애니 목록으로 간다 --%>
<%-- msg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니다) --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}/anime/list.do')
</script>
