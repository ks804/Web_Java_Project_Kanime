<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 추천 글 입력에 문제가 있을 때 (RecommendWriteController, RecommendUpdateController가 보낸다) --%>
<%--   제목·내용이 비었거나 너무 길 때, 금지어가 들어 있을 때, 사진이 5MB를 넘거나 jpg·png·gif가 아닐 때 --%>
<%-- 저장하지 않고, 안내 후 바로 전 화면(입력 화면)으로 돌아간다. 뒤로 가기라서 입력했던 제목·내용이 남는다 --%>
<%-- (고른 사진 파일은 브라우저가 지워서 다시 골라야 한다) --%>
<%-- errorMsg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니고, 작은따옴표를 쓰지 않는다) --%>
<script>
	alert('${ errorMsg }')
	history.back()
</script>
