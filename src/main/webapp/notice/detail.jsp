<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>공지 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [목록]을 누르면 공지 목록으로 간다
		let listBtn = document.querySelector('#listBtn')

		listBtn.addEventListener('click', function() {
			location.href = '${pageContext.request.contextPath}/notice/list.do'
		})

		// [삭제]를 누르면 확인 창을 띄우고, [확인]을 누를 때만 삭제한다
		// (관리자가 아니면 버튼이 없으므로, 버튼이 있을 때만 이벤트를 단다)
		let deleteBtn = document.querySelector('#deleteBtn')

		if(deleteBtn != null) {
			deleteBtn.addEventListener('click', function() {
				if(confirm('공지를 삭제하시겠습니까?')) {
					location.href = '${pageContext.request.contextPath}/notice/delete.do?no=${ notice.no }'
				}
			})
		}
	})
</script>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<%-- 왼쪽 [목록], 오른쪽 [수정][삭제] (수정·삭제는 관리자에게만 보인다. 누르면 서버에서도 관리자인지 다시 확인한다) --%>
		<div class="notice-top">
			<button type="button" id="listBtn" class="btn-back">목록</button>
			<c:if test="${ sessionScope.loginUser.role == 'A' }">
				<div class="notice-btns">
					<a href="${pageContext.request.contextPath}/notice/updateForm.do?no=${ notice.no }">수정</a>
					<button type="button" id="deleteBtn">삭제</button>
				</div>
			</c:if>
		</div>

		<%-- 제목과 내용은 관리자가 입력한 값이라 c:out으로 출력 --%>
		<h2 class="page-title"><c:out value="${ notice.title }" /></h2>

		<%-- 작성일. 수정일이 있으면 수정한 공지라서 '· 수정됨'을 붙인다 --%>
		<p class="notice-info">
			${ notice.regDate }
			<c:if test="${ not empty notice.modDate }">· 수정됨</c:if>
		</p>

		<p class="notice-content"><c:out value="${ notice.content }" /></p>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
