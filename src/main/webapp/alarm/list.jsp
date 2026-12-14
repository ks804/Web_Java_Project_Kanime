<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>알림 - Kanime</title>
<script>
	document.addEventListener('DOMContentLoaded', function() {

		// [읽은 알림 지우기]를 누르면 확인 창을 띄우고, [확인]을 누를 때만 form을 보낸다
		// (받은 알림이 없으면 버튼이 없으므로, 버튼이 있을 때만 이벤트를 단다)
		let deleteReadBtn = document.querySelector('#deleteReadBtn')

		if(deleteReadBtn != null) {
			deleteReadBtn.addEventListener('click', function() {
				if(confirm('읽은 알림을 모두 지우시겠습니까?')) {
					document.querySelector('#deleteReadForm').submit()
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
		<%-- 왼쪽 제목, 오른쪽 [모두 읽음] [읽은 알림 지우기] (받은 알림이 있을 때만 보인다) --%>
		<div class="notice-top">
			<h2 class="page-title">알림</h2>
			<c:if test="${ not empty alarmList }">
				<div class="notice-btns">
					<form action="${pageContext.request.contextPath}/alarm/readAll.do" method="post">
						<button type="submit">모두 읽음</button>
					</form>
					<form id="deleteReadForm" action="${pageContext.request.contextPath}/alarm/deleteRead.do" method="post">
						<button type="button" id="deleteReadBtn">읽은 알림 지우기</button>
					</form>
				</div>
			</c:if>
		</div>

		<c:choose>
			<c:when test="${ empty alarmList }">
				<p class="empty-msg">받은 알림이 없습니다.</p>
			</c:when>
			<c:otherwise>
				<ul class="alarm-list">
					<c:forEach var="alarm" items="${ alarmList }">
						<%-- 읽지 않은 알림(read_yn 'N')은 unread를 붙여서 눈에 띄게 보여 준다 --%>
						<li class="${ alarm.readYn == 'N' ? 'unread' : '' }">
							<%-- 알림 종류 : 'R' 답글, 'N' 공지 --%>
							<span class="alarm-type">${ alarm.alarmType == 'R' ? '답글' : '공지' }</span>

							<%-- 문구를 누르면 읽음으로 바꾸고, 답글이 달린 곳(또는 새 공지)으로 간다 --%>
							<%-- 문구에는 닉네임·애니 제목·공지 제목이 들어 있어서 c:out으로 출력 --%>
							<a class="alarm-msg" href="${pageContext.request.contextPath}/alarm/read.do?no=${ alarm.no }">
								<c:out value="${ alarm.message }" />
							</a>

							<span class="alarm-date">${ alarm.regDate }</span>
						</li>
					</c:forEach>
				</ul>
			</c:otherwise>
		</c:choose>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>
</body>
</html>
