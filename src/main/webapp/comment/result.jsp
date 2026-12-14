<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 댓글 수정·삭제·답글·좋아요를 처리하지 못했을 때 (Comment...Controller들이 보낸다) --%>
<%-- 안내 문구(msg)를 알림으로 띄우고, 그 애니의 상세 화면으로 돌아간다 --%>
<%--   예) 이미 삭제되었거나 없는 댓글, 권한 없음, 답글에 답글, 잘못된 요청 --%>
<%-- msg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니다) --%>
<%-- 처리에 성공하면 이 화면을 거치지 않고 Controller가 상세 화면으로 바로 redirect한다 --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 (상세에서 뒤로 가기를 눌러도 처리를 다시 보내지 않게) --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}/anime/detail.do?no=${ animeNo }')
</script>
