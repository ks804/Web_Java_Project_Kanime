<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<h2 class="page-title">댓글 수정</h2>
		<p class="update-anime">애니 : <c:out value="${ comment.animeTitle }" /></p>

		<%-- 기존 내용을 입력칸에 채워 둔다. 저장하면 update.do로 보내고, 취소하면 애니 상세로 돌아간다 --%>
		<%-- (textarea 안에 공백·줄바꿈이 끼지 않게 태그를 붙여 쓴다) --%>
		<%-- 보던 페이지(currentPage)도 같이 보내서, 저장하거나 취소하면 그 페이지의 이 댓글 자리로 돌아간다 --%>
		<form class="comment-form" action="${pageContext.request.contextPath}/comment/update.do" method="post">
			<input type="hidden" name="no" value="${ comment.no }">
			<input type="hidden" name="animeNo" value="${ comment.animeNo }">
			<input type="hidden" name="page" value="${ currentPage }">
			<textarea name="content" rows="5" maxlength="500" required><c:out value="${ comment.content }" /></textarea>
			<div class="form-btns">
				<a class="btn-cancel" href="${pageContext.request.contextPath}/anime/detail.do?no=${ comment.animeNo }&page=${ currentPage }#comment${ comment.no }">취소</a>
				<button type="submit">저장</button>
			</div>
		</form>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
