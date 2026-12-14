<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 프로필 카드 (F-27) : 배너 + 프로필 사진 + 닉네임 --%>
<%-- 내 정보 화면(myInfo.jsp)과 프로필 화면(profile.jsp)이 jsp:include로 같이 쓴다 --%>
<%-- 두 화면의 Controller가 공유영역에 담은 member(닉네임, 프로필 사진, 배너 사진, 배너 색)로 그린다 --%>
<div class="profile-card">

	<%-- 배너 : 고른 색(banner-red, banner-blue …)을 칠하고, 배너 사진이 있으면 그 위를 사진으로 덮는다 --%>
	<%--   사진 파일이 없어졌으면(서버 Clean 등) img를 숨겨서 배너 색이 보이게 한다 --%>
	<div class="profile-banner banner-<c:out value='${ member.bannerColor }' />">
		<c:if test="${ not empty member.bannerPhoto }">
			<img class="banner-img" src="${pageContext.request.contextPath}/upload/<c:out value='${ member.bannerPhoto }' />"
			     alt="배너 사진" onerror="this.style.display='none'">
		</c:if>
	</div>

	<div class="profile-body">
		<%-- 프로필 사진 : 사진이 없거나 파일이 없어졌으면 'PHOTO' 자리 표시가 보인다 (포스터와 같은 방법) --%>
		<div class="profile-photo">
			<div class="profile-photo-placeholder">PHOTO</div>
			<c:if test="${ not empty member.profilePhoto }">
				<img src="${pageContext.request.contextPath}/upload/<c:out value='${ member.profilePhoto }' />"
				     alt="프로필 사진" onerror="this.style.display='none'">
			</c:if>
		</div>

		<%-- 닉네임은 사용자가 입력한 값이라 c:out으로 출력 --%>
		<div class="profile-name"><c:out value="${ member.nickname }" /></div>
	</div>
</div>
