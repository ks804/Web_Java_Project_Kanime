<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 닉네임 변경 결과 알림을 띄우고 내 정보 화면으로 이동한다 (MemberNickname...Controller들이 보낸다) --%>
<%--   변경했을 때 : '닉네임이 변경되었습니다.' --%>
<%--   1주일 안에 다시 바꾸려 할 때 : 다시 바꿀 수 있는 날짜 안내 --%>
<%-- msg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니다) --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 (내 정보에서 뒤로 가기를 눌러도 변경을 다시 보내지 않게) --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}/member/myInfo.do')
</script>
