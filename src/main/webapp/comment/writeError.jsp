<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 댓글·답글 내용이 비어 있거나 500자를 넘을 때 (CommentWrite·CommentUpdate·CommentReplyController가 보낸다) --%>
<%-- 작성 제한(댓글 3개, 10초)에 걸렸을 때도 여기로 온다 (CommentWrite·CommentReplyController) --%>
<%-- 금지어가 들어 있을 때도 여기로 온다 (CommentWrite·CommentUpdate·CommentReplyController) --%>
<%-- (errorMsg가 alert('...') 안에 들어가므로 Controller는 안내 문구에 작은따옴표를 쓰지 않는다) --%>
<%-- 안내 후 바로 전 화면(애니 상세)으로 돌아간다. 뒤로 가기라서 입력했던 내용이 입력칸에 남는다 --%>
<%-- errorMsg는 Controller가 정한 안내 문구다 (사용자가 입력한 값이 아니다) --%>
<script>
	alert('${ errorMsg }')
	history.back()
</script>
