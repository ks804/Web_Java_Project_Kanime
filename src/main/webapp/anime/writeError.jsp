<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 애니 등록·수정 입력이 잘못됐을 때 (AnimeWriteController, AnimeUpdateController가 보낸다) --%>
<%--   제목이 비었거나 길 때, 장르를 고르지 않았을 때, 등급을 고르지 않았을 때, 줄거리·포스터 파일명이 길거나 포스터에 폴더 경로가 있을 때 --%>
<%-- 저장하지 않고, 안내 후 바로 전 화면(입력 화면)으로 돌아간다. 뒤로 가기라서 입력했던 내용이 남는다 --%>
<%-- errorMsg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니다. alert('...') 안에 들어가므로 작은따옴표를 쓰지 않는다) --%>
<script>
	alert('${ errorMsg }')
	history.back()
</script>
