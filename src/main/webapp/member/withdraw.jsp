<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 회원 탈퇴 결과 알림 (MemberWithdrawFormController, MemberWithdrawController가 보낸다) --%>
<%-- 안내 문구(msg)를 알림으로 띄우고, Controller가 정한 주소(url)로 이동한다 --%>
<%--   탈퇴 완료 → 메인("/") / 관리자라서 탈퇴할 수 없음 → 내 정보("/member/myInfo.do") --%>
<%-- msg와 url은 Controller가 정한 값이다 (사용자가 입력한 값이 아니다) --%>
<%-- location.replace는 이 처리 화면을 방문 기록에 남기지 않는다 (뒤로 가기를 눌러도 탈퇴 요청을 다시 보내지 않게) --%>
<script>
	alert('${ msg }')
	location.replace('${pageContext.request.contextPath}${ url }')
</script>
