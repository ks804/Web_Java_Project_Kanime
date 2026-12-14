<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 추천 글 작성과 수정이 같이 쓰는 입력 화면 --%>
<%--   작성 : RecommendWriteFormController가 보낸다 (recommend가 없다 → 빈 입력칸, write.do로 저장) --%>
<%--   수정 : RecommendUpdateFormController가 보낸다 (recommend가 있다 → 기존 제목·내용·사진을 채우고, update.do로 저장) --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>추천 게시판 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [저장]을 누르면 고른 사진이 5MB를 넘는지 먼저 확인한다 (넘으면 보내지 않는다)
		// (큰 파일을 서버까지 보내지 않으려고 미리 확인하는 것이고, 서버에서도 다시 확인한다)
		let recommendForm = document.querySelector('#recommendForm')

		recommendForm.addEventListener('submit', function(event) {
			let photo = document.querySelector('#photo')

			if(photo.files.length > 0 && photo.files[0].size > 5 * 1024 * 1024) {
				alert('사진은 5MB까지 올릴 수 있습니다.')
				event.preventDefault()
			}
		})
	})
</script>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<c:choose>
			<c:when test="${ empty recommend }">
				<h2 class="page-title">추천 글 쓰기</h2>
			</c:when>
			<c:otherwise>
				<h2 class="page-title">추천 글 수정</h2>
			</c:otherwise>
		</c:choose>

		<%-- 작성이면 write.do, 수정이면 update.do로 보낸다 --%>
		<%-- 사진 파일을 같이 보내려면 enctype="multipart/form-data"가 있어야 한다 (없으면 파일 이름만 가고 파일은 안 간다) --%>
		<form id="recommendForm" class="notice-form" method="post" enctype="multipart/form-data"
		      action="${pageContext.request.contextPath}/recommend/${ empty recommend ? 'write.do' : 'update.do' }">

			<%-- 수정할 때만 몇 번 글인지 같이 보낸다 --%>
			<c:if test="${ not empty recommend }">
				<input type="hidden" name="no" value="${ recommend.no }">
			</c:if>

			<label for="title">제목 <span class="form-hint">최대 100자</span></label>
			<input type="text" id="title" name="title" maxlength="100" required
			       value="<c:out value='${ recommend.title }' />">

			<%-- textarea 안에 공백·줄바꿈이 끼지 않게 태그를 붙여 쓴다 --%>
			<label for="content">내용 <span class="form-hint">최대 1000자, 줄바꿈은 그대로 보입니다</span></label>
			<textarea id="content" name="content" rows="12" maxlength="1000" required><c:out value="${ recommend.content }" /></textarea>

			<label for="photo">사진 <span class="form-hint">선택, jpg·png·gif 파일, 5MB까지</span></label>

			<%-- 수정할 때 지금 사진이 있으면 작게 보여 주고, '사진 삭제' 체크박스를 둔다 --%>
			<c:if test="${ not empty recommend.photo }">
				<div class="now-photo">
					<img src="${pageContext.request.contextPath}/upload/<c:out value='${ recommend.photo }' />"
					     alt="지금 사진" onerror="this.style.display='none'">
					<label class="photo-delete"><input type="checkbox" name="deletePhoto" value="Y"> 사진 삭제</label>
				</div>
				<p class="photo-hint">새 사진을 고르면 지금 사진 대신 새 사진이 들어갑니다.</p>
			</c:if>

			<%-- accept : 파일 고르는 창에 사진 파일만 보이게 한다 (서버에서도 확장자를 다시 확인한다) --%>
			<input type="file" id="photo" name="photo" accept=".jpg,.jpeg,.png,.gif">

			<%-- 취소 : 작성이면 목록, 수정이면 보던 글로 돌아간다 --%>
			<div class="form-btns">
				<c:choose>
					<c:when test="${ empty recommend }">
						<a class="btn-cancel" href="${pageContext.request.contextPath}/recommend/list.do">취소</a>
					</c:when>
					<c:otherwise>
						<a class="btn-cancel" href="${pageContext.request.contextPath}/recommend/detail.do?no=${ recommend.no }">취소</a>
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
