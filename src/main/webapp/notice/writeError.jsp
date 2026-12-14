<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 공지 제목·내용이 비어 있거나 너무 길 때 (NoticeWriteController, NoticeUpdateController가 보낸다) --%>
<%-- 저장하지 않고, 안내 후 바로 전 화면(입력 화면)으로 돌아간다. 뒤로 가기라서 입력했던 내용이 남는다 --%>
<%-- errorMsg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니다) --%>
<script>
	alert('${ errorMsg }')
	history.back()
</script>
