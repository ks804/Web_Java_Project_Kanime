<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 공지 작성과 수정이 같이 쓰는 입력 화면 --%>
<%--   작성 : NoticeWriteFormController가 보낸다 (notice가 없다 → 빈 입력칸, write.do로 저장) --%>
<%--   수정 : NoticeUpdateFormController가 보낸다 (notice가 있다 → 기존 제목·내용을 채우고, update.do로 저장) --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>공지 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<c:choose>
			<c:when test="${ empty notice }">
				<h2 class="page-title">공지 작성</h2>
			</c:when>
			<c:otherwise>
				<h2 class="page-title">공지 수정</h2>
			</c:otherwise>
		</c:choose>

		<%-- 작성이면 write.do, 수정이면 update.do로 보낸다 --%>
		<form class="notice-form" method="post"
		      action="${pageContext.request.contextPath}/notice/${ empty notice ? 'write.do' : 'update.do' }">

			<%-- 수정할 때만 몇 번 공지인지 같이 보낸다 --%>
			<c:if test="${ not empty notice }">
				<input type="hidden" name="no" value="${ notice.no }">
			</c:if>

			<label for="title">제목 <span class="form-hint">최대 100자</span></label>
			<input type="text" id="title" name="title" maxlength="100" required
			       value="<c:out value='${ notice.title }' />">

			<%-- textarea 안에 공백·줄바꿈이 끼지 않게 태그를 붙여 쓴다 --%>
			<label for="content">내용 <span class="form-hint">최대 1000자, 줄바꿈은 그대로 보입니다</span></label>
			<textarea id="content" name="content" rows="12" maxlength="1000" required><c:out value="${ notice.content }" /></textarea>

			<%-- 취소 : 작성이면 공지 목록, 수정이면 보던 공지로 돌아간다 --%>
			<div class="form-btns">
				<c:choose>
					<c:when test="${ empty notice }">
						<a class="btn-cancel" href="${pageContext.request.contextPath}/notice/list.do">취소</a>
					</c:when>
					<c:otherwise>
						<a class="btn-cancel" href="${pageContext.request.contextPath}/notice/detail.do?no=${ notice.no }">취소</a>
					</c:otherwise>
				</c:choose>
				<button type="submit">저장</button>
			</div>
		</form>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
