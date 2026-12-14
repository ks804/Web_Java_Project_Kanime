<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 모든 화면의 <header> 안에 들어가는 상단 메뉴 (로고, 메뉴, 로그인 메뉴) --%>
<%-- 수업 topMenu.jsp처럼 CSS 파일도 여기서 불러온다 (그래서 화면 JSP마다 link를 쓰지 않는다) --%>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/resources/css/layout.css"/>
<link rel="stylesheet" href="${ pageContext.request.contextPath }/resources/css/kanime.css"/>
<div class="header-inner">
	<%-- 로고를 누르면 검색·필터 없는 메인(애니 목록)으로 간다 --%>
	<a class="logo" href="${ pageContext.request.contextPath }/anime/list.do">Kanime</a>

	<nav class="menu">
		<a href="${ pageContext.request.contextPath }/anime/list.do">애니 목록</a>
		<a href="${ pageContext.request.contextPath }/notice/list.do">공지</a>
		<a href="${ pageContext.request.contextPath }/recommend/list.do">추천 게시판</a>
	</nav>

	<%-- 세션에 loginUser가 있으면 로그인한 상태 : '닉네임님'·내 정보·로그아웃 / 없으면 : 로그인·회원가입 --%>
	<%-- 30분 동안 요청이 없어 세션이 끝나면 loginUser도 없어지므로 자동으로 로그인·회원가입이 보인다 --%>
	<div class="login-menu">
		<c:choose>
			<c:when test="${ not empty sessionScope.loginUser }">
				<%-- 관리자(role 'A')는 닉네임 대신 '관리자'로 표시한다. 닉네임은 사용자가 입력한 값이라 c:out으로 출력 --%>
				<span class="login-name"><c:out value="${ sessionScope.loginUser.role == 'A' ? '관리자' : sessionScope.loginUser.nickname }" />님</span>
				<%-- 알림 (F-26) : 읽지 않은 알림이 있으면 빨간 숫자를 붙인다 --%>
				<%-- alarmCount는 DispatcherServlet이 화면으로 가기 전에 세어서 담아 준다 --%>
				<a href="${ pageContext.request.contextPath }/alarm/list.do">알림<c:if test="${ alarmCount > 0 }"> <span class="alarm-count">${ alarmCount }</span></c:if></a>
				<a href="${ pageContext.request.contextPath }/member/myInfo.do">내 정보</a>
				<button type="button" id="logoutBtn">로그아웃</button>
			</c:when>
			<c:otherwise>
				<a href="${ pageContext.request.contextPath }/member/loginForm.do">로그인</a>
				<a href="${ pageContext.request.contextPath }/member/joinForm.do">회원가입</a>
			</c:otherwise>
		</c:choose>
	</div>
</div>

<script>
	// 로그아웃 버튼을 누르면 확인 창을 띄우고, [확인]을 누를 때만 로그아웃한다
	document.addEventListener('DOMContentLoaded', function() {

		let logoutBtn = document.querySelector('#logoutBtn')

		// 로그인하지 않은 상태에서는 버튼이 없으므로, 버튼이 있을 때만 이벤트를 단다
		if(logoutBtn != null) {
			logoutBtn.addEventListener('click', function() {
				if(confirm('로그아웃하시겠습니까?')) {
					location.href = '${ pageContext.request.contextPath }/member/logout.do'
				}
			})
		}
	})
</script>
