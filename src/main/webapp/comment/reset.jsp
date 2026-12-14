<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 전체 댓글 초기화 결과 알림 (CommentResetFormController, CommentResetController가 보낸다) --%>
<%-- 안내 문구(msg)를 알림으로 띄우고, Controller가 정한 주소(url)로 이동한다 --%>
<%--   초기화 완료 → 애니 목록("/anime/list.do") / 지울 댓글이 없음, 관리자가 아님 → 내 정보("/member/myInfo.do") --%>
<%-- msg와 url은 Controller가 정한 값이다 (사용자가 입력한 값이 아니다) --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 (뒤로 가기를 눌러도 초기화 요청을 다시 보내지 않게) --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}${ url }')
</script>
