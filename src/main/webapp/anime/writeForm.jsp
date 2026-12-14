<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 애니 등록과 정보 수정이 같이 쓰는 입력 화면 (관리자) --%>
<%--   등록 : AnimeWriteFormController가 보낸다 (anime가 없다 → 빈 입력칸, write.do로 저장) --%>
<%--   수정 : AnimeUpdateFormController가 보낸다 (anime가 있다 → 기존 정보를 채우고, update.do로 저장) --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>애니 관리 - Kanime</title>
</head>
<body>
	<header>
		<jsp:include page="/include/topMenu.jsp" />
	</header>

	<section>
		<c:choose>
			<c:when test="${ empty anime }">
				<h2 class="page-title">애니 등록</h2>
			</c:when>
			<c:otherwise>
				<h2 class="page-title">애니 정보 수정</h2>
			</c:otherwise>
		</c:choose>

		<%-- 등록이면 write.do, 수정이면 update.do로 보낸다 --%>
		<form class="anime-form" method="post"
		      action="${pageContext.request.contextPath}/anime/${ empty anime ? 'write.do' : 'update.do' }">

			<%-- 수정할 때만 몇 번 애니인지 같이 보낸다 --%>
			<c:if test="${ not empty anime }">
				<input type="hidden" name="no" value="${ anime.no }">
			</c:if>

			<label for="title">제목 <span class="form-hint">최대 100자</span></label>
			<input type="text" id="title" name="title" maxlength="100" required
			       value="<c:out value='${ anime.title }' />">

			<%-- 장르 : 여러 개 고를 수 있다. 체크한 것만 같은 이름(genre)으로 모두 간다 --%>
			<%--   수정이면 genreChecked[장르]가 "checked"라서 저장된 장르에 미리 체크된다 (등록이면 genreChecked가 없어서 빈 값) --%>
			<%--   하나도 고르지 않았는지는 서버에서 확인한다 --%>
			<p class="form-label">장르 <span class="form-hint">하나 이상 고르세요</span></p>
			<div class="genre-checks">
				<c:forEach var="genre" items="${ genreList }">
					<label><input type="checkbox" name="genre" value="${ genre }" ${ genreChecked[genre] }> ${ genre }</label>
				</c:forEach>
			</div>

			<%-- 등급 : 수정이면 저장된 등급을 미리 고른다 --%>
			<label for="grade">등급</label>
			<select id="grade" name="grade" required>
				<option value="">등급 선택</option>
				<c:forEach var="grade" items="${ gradeList }">
					<option value="${ grade }" ${ anime.grade == grade ? 'selected' : '' }>${ grade }</option>
				</c:forEach>
			</select>

			<%-- textarea 안에 공백·줄바꿈이 끼지 않게 태그를 붙여 쓴다 --%>
			<label for="story">줄거리 <span class="form-hint">최대 300자, 비워 두어도 됩니다</span></label>
			<textarea id="story" name="story" rows="6" maxlength="300"><c:out value="${ anime.story }" /></textarea>

			<%-- 포스터 : 이미지 파일은 images 폴더에 직접 넣고, 여기에는 파일명만 적는다 --%>
			<label for="poster">포스터 파일명 <span class="form-hint">images 폴더에 넣은 파일 이름, 비워 두면 'POSTER 2:3' 자리 표시가 보입니다</span></label>
			<input type="text" id="poster" name="poster" maxlength="100" placeholder="예: 귀멸의 칼날.jpg"
			       value="<c:out value='${ anime.poster }' />">

			<%-- 취소 : 등록이면 애니 목록, 수정이면 보던 애니로 돌아간다 --%>
			<div class="form-btns">
				<c:choose>
					<c:when test="${ empty anime }">
						<a class="btn-cancel" href="${pageContext.request.contextPath}/anime/list.do">취소</a>
					</c:when>
					<c:otherwise>
						<a class="btn-cancel" href="${pageContext.request.contextPath}/anime/detail.do?no=${ anime.no }">취소</a>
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
