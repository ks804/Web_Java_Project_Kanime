<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 관리자가 아닌 회원이 공지 작성·수정·삭제를 요청했을 때 (Notice...Controller들이 보낸다) --%>
<%-- 안내 문구(msg)를 알림으로 띄우고 공지 목록으로 간다 --%>
<%-- msg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니다) --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}/notice/list.do')
</script>
