<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 프로필에 문제가 있을 때 (F-27) --%>
<%--   MemberProfileController : 없는 회원(또는 관리자)의 프로필을 열었을 때 --%>
<%--   MemberProfileEditController : 사진이 5MB를 넘거나 jpg·png·gif가 아닐 때, 배너 색을 고르지 않았을 때 --%>
<%-- 안내 후 바로 전 화면으로 돌아간다 (프로필 꾸미기에서 고른 사진 파일은 브라우저가 지워서 다시 골라야 한다) --%>
<%-- errorMsg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니고, 작은따옴표를 쓰지 않는다) --%>
<script>
	alert('${ errorMsg }')
	history.back()
</script>
