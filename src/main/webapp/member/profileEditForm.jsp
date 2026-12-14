<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 프로필 꾸미기 화면 (F-27) : MemberProfileEditFormController가 보낸다 --%>
<%--   member : 지금 프로필(프로필 사진, 배너 사진, 배너 색) / colorList, colorNameList : 배너 색 8개와 이름 8개 --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>프로필 꾸미기 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [저장]을 누르면 고른 사진이 5MB를 넘는지 먼저 확인한다 (넘으면 보내지 않는다)
		// (큰 파일을 서버까지 보내지 않으려고 미리 확인하는 것이고, 서버에서도 다시 확인한다)
		let profileForm = document.querySelector('#profileForm')

		profileForm.addEventListener('submit', function(event) {
			let profilePhoto = document.querySelector('#profilePhoto')
			let bannerPhoto = document.querySelector('#bannerPhoto')

			if(profilePhoto.files.length > 0 && profilePhoto.files[0].size > 5 * 1024 * 1024) {
				alert('사진은 5MB까지 올릴 수 있습니다.')
				event.preventDefault()
			} else if(bannerPhoto.files.length > 0 && bannerPhoto.files[0].size > 5 * 1024 * 1024) {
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
		<h2 class="page-title">프로필 꾸미기</h2>

		<%-- 사진 파일을 같이 보내려면 enctype="multipart/form-data"가 있어야 한다 (추천 게시판 글쓰기와 같다) --%>
		<form id="profileForm" class="notice-form" method="post" enctype="multipart/form-data"
		      action="${pageContext.request.contextPath}/member/profileEdit.do">

			<%-- 1. 프로필 사진 : 지금 사진이 있으면 작게 보여 주고, '사진 삭제' 체크박스를 둔다 --%>
			<label for="profilePhoto">프로필 사진 <span class="form-hint">선택, jpg·png·gif 파일, 5MB까지</span></label>
			<c:if test="${ not empty member.profilePhoto }">
				<div class="now-photo">
					<img class="now-profile" src="${pageContext.request.contextPath}/upload/<c:out value='${ member.profilePhoto }' />"
					     alt="지금 프로필 사진" onerror="this.style.display='none'">
					<label class="photo-delete"><input type="checkbox" name="deleteProfilePhoto" value="Y"> 사진 삭제</label>
				</div>
				<p class="photo-hint">새 사진을 고르면 지금 사진 대신 새 사진이 들어갑니다.</p>
			</c:if>
			<input type="file" id="profilePhoto" name="profilePhoto" accept=".jpg,.jpeg,.png,.gif">

			<%-- 2. 배너 사진 : 프로필 사진과 같은 방법 --%>
			<label for="bannerPhoto">배너 사진 <span class="form-hint">선택, jpg·png·gif 파일, 5MB까지, 가로로 긴 사진이 잘 어울립니다</span></label>
			<c:if test="${ not empty member.bannerPhoto }">
				<div class="now-photo">
					<img src="${pageContext.request.contextPath}/upload/<c:out value='${ member.bannerPhoto }' />"
					     alt="지금 배너 사진" onerror="this.style.display='none'">
					<label class="photo-delete"><input type="checkbox" name="deleteBannerPhoto" value="Y"> 사진 삭제</label>
				</div>
				<p class="photo-hint">새 사진을 고르면 지금 사진 대신 새 사진이 들어갑니다.</p>
			</c:if>
			<input type="file" id="bannerPhoto" name="bannerPhoto" accept=".jpg,.jpeg,.png,.gif">

			<%-- 3. 배너 색 : 정해 둔 8개 중 하나 (지금 색에 체크해 둔다) --%>
			<%--   colorList[i]는 저장하는 값(red …), colorNameList[i]는 화면에 보여 줄 이름(빨강 …)이다 --%>
			<p class="form-label">배너 색 <span class="form-hint">배너 사진이 없을 때 보입니다</span></p>
			<div class="color-list">
				<c:forEach var="color" items="${ colorList }" varStatus="status">
					<label class="color-item">
						<input type="radio" name="bannerColor" value="${ color }" ${ member.bannerColor == color ? 'checked' : '' }>
						<span class="color-dot banner-${ color }"></span>
						${ colorNameList[status.index] }
					</label>
				</c:forEach>
			</div>

			<%-- 취소 : 저장하지 않고 내 정보 화면으로 돌아간다 --%>
			<div class="form-btns">
				<a class="btn-cancel" href="${pageContext.request.contextPath}/member/myInfo.do">취소</a>
				<button type="submit">저장</button>
			</div>
		</form>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
