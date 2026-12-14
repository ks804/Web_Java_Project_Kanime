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
		<%-- 왼쪽 [뒤로 가기], 오른쪽 [정보 수정] (관리자에게만 보인다. 누르면 서버에서도 관리자인지 다시 확인한다) --%>
		<div class="anime-top">
			<%-- 바로 전 화면(검색 결과, 내 정보 등)으로 돌아간다 --%>
			<button type="button" id="backBtn" class="btn-back">← 뒤로 가기</button>
			<c:if test="${ sessionScope.loginUser.role == 'A' }">
				<div class="anime-btns">
					<a href="${pageContext.request.contextPath}/anime/updateForm.do?no=${ anime.no }">정보 수정</a>
				</div>
			</c:if>
		</div>

		<div class="detail">
			<%-- 포스터 : 목록과 같은 방식으로, 파일이 없으면 'POSTER 2:3' 자리 표시가 보인다 --%>
			<div class="poster detail-poster">
				<img class="poster-img" src="${pageContext.request.contextPath}/images/<c:out value='${ anime.poster }' />"
				     alt="<c:out value='${ anime.title }' /> 포스터" onerror="this.style.display='none'">
				<div class="poster-placeholder">POSTER<br>2:3</div>
			</div>

			<div class="detail-info">
				<h2 class="detail-title">
					<c:out value="${ anime.title }" />
					<span class="detail-grade">${ anime.grade }</span>
				</h2>
				<p class="detail-genre"><c:out value="${ anime.genre }" /></p>

				<h3 class="detail-sub">줄거리</h3>
				<p class="detail-text"><c:out value="${ anime.story }" /></p>
			</div>
		</div>

		<%-- 댓글 : 로그인했으면 입력칸, 안 했으면 '로그인하고 댓글 쓰기' 링크를 보여 준다 --%>
		<%--        댓글 목록(F-11)은 이 아래에 넣는다 --%>
		<%-- id="comments" : 페이지 번호를 누르거나 댓글을 지운 뒤 화면이 이 자리로 바로 내려오게 한다 (주소 끝의 #comments) --%>
		<div class="comment-section" id="comments">
			<h3 class="sub-title">댓글</h3>

			<%-- 작성 제한(F-19) : 일반 회원이 이 애니에 댓글 3개를 다 썼으면 입력칸 대신 안내를 보여 준다 --%>
			<%--   myCommentCount는 일반 회원일 때만 Controller가 담는다 (관리자는 제한이 없어서 비어 있다) --%>
			<%--   등록할 때 서버에서도 3개와 10초 제한을 다시 확인한다 --%>
			<c:choose>
				<c:when test="${ empty sessionScope.loginUser }">
					<p class="login-to-comment">
						<a href="${pageContext.request.contextPath}/member/loginForm.do">로그인하고 댓글 쓰기</a>
					</p>
				</c:when>
				<c:when test="${ not empty myCommentCount and myCommentCount >= 3 }">
					<p class="comment-limit-msg">
						이 애니에는 댓글을 3개까지 쓸 수 있습니다. (내 댓글을 지우면 다시 쓸 수 있습니다)
					</p>
				</c:when>
				<c:otherwise>
					<%-- 작성자는 입력받지 않는다 (서버에서 로그인한 회원으로 정한다) --%>
					<%-- maxlength로 500자까지만 입력되게 하고, 서버에서도 한 번 더 확인한다 --%>
					<form class="comment-form" action="${pageContext.request.contextPath}/comment/write.do" method="post">
						<input type="hidden" name="animeNo" value="${ anime.no }">
						<%-- 일반 회원에게만 이 애니에 쓴 내 댓글 수를 보여 준다 (답글은 세지 않는다) --%>
						<c:if test="${ not empty myCommentCount }">
							<span class="comment-count">내 댓글 ${ myCommentCount } / 3</span>
						</c:if>
						<textarea name="content" rows="3" maxlength="500" required
						          placeholder="다양한 의견을 남겨보세요... (500자까지)"></textarea>
						<button type="submit">등록</button>
					</form>
				</c:otherwise>
			</c:choose>

			<%-- 댓글 목록 : DAO에서 '최근에 댓글·답글이 쓰인 묶음부터, 답글은 원댓글 바로 아래에 오래된 순'으로 꺼내 온다 --%>
			<%--   (묶음 = 원댓글과 거기에 달린 답글. 답글이 달리면 그 묶음이 1페이지 맨 위로 올라간다) --%>
			<c:choose>
				<c:when test="${ empty commentList }">
					<p class="empty-msg">등록된 댓글이 없습니다.</p>
				</c:when>
				<c:otherwise>
					<ul class="comment-list">
						<c:forEach var="comment" items="${ commentList }">
							<%-- 답글(parentNo가 0이 아님)이면 reply 클래스를 붙여 들여 쓴다 --%>
							<%-- id는 좋아요를 누른 뒤 이 댓글 위치로 돌아오려고 붙인다 (#comment번호) --%>
							<li class="comment-item ${ comment.parentNo != 0 ? 'reply' : '' }" id="comment${ comment.no }">
								<div class="comment-head">
									<span class="comment-writer">
										<c:if test="${ comment.parentNo != 0 }">↳ </c:if>
										<%-- 관리자(role 'A')가 쓴 댓글은 닉네임 대신 '관리자' (누를 수 없다) --%>
										<%-- 일반 회원은 닉네임을 누르면 그 회원의 간이 프로필로 간다 (F-27). 닉네임은 사용자가 입력한 값이라 c:out --%>
										<c:choose>
											<c:when test="${ comment.role == 'A' }">관리자</c:when>
											<c:otherwise>
												<%-- c:url : 주소 앞에 컨텍스트 경로(/Web_Java_Project_Kanime)를 자동으로 붙인다 --%>
												<%-- c:param : 닉네임의 한글·띄어쓰기·특수문자를 주소에 쓸 수 있는 글자로 바꿔 붙인다(URL 인코딩) --%>
												<c:url var="profileUrl" value="/member/profile.do">
													<c:param name="nickname" value="${ comment.nickname }" />
												</c:url>
												<a class="writer-link" href="${ profileUrl }"><c:out value="${ comment.nickname }" /></a>
											</c:otherwise>
										</c:choose>
									</span>
									<span class="comment-info">${ comment.regDate }</span>

									<%-- [답글] : 원댓글에만 / [수정] : 본인 댓글에만 / [삭제] : 본인 댓글이거나 관리자일 때 --%>
									<%-- (버튼을 숨기는 것과 별개로 Controller에서도 다시 확인한다) --%>
									<c:if test="${ not empty sessionScope.loginUser }">
										<span class="comment-btns">
											<c:if test="${ comment.parentNo == 0 }">
												<button type="button" class="btn-reply" data-no="${ comment.no }">답글</button>
											</c:if>
											<c:if test="${ comment.memberId == sessionScope.loginUser.id }">
												<a href="${pageContext.request.contextPath}/comment/updateForm.do?no=${ comment.no }&animeNo=${ anime.no }&page=${ currentPage }">수정</a>
											</c:if>
											<c:if test="${ comment.memberId == sessionScope.loginUser.id or sessionScope.loginUser.role == 'A' }">
												<button type="button" class="btn-delete" data-no="${ comment.no }" data-reply="${ comment.parentNo != 0 }">삭제</button>
											</c:if>
										</span>
									</c:if>
								</div>
								<p class="comment-content"><c:out value="${ comment.content }" /></p>

								<%-- 좋아요·싫어요 버튼 : 누르면 like.do로 간다 (로그인하지 않았으면 DispatcherServlet이 로그인 화면으로 보낸다) --%>
								<%-- 내가 누른 쪽(myLike)에는 on 클래스를 붙여 빨간색으로 보여 준다 --%>
								<%-- 싫어요 수는 1개 이상이면 앞에 '-'를 붙이고, 0개이면 그냥 0 --%>
								<%-- 지금 페이지(page)도 같이 보내서, 누른 뒤 이 페이지로 돌아온다 (수정·삭제도 같다) --%>
								<%-- (답글은 그 묶음이 1페이지 맨 위로 올라가므로 페이지를 보내지 않고 1페이지로 간다) --%>
								<div class="comment-likes">
									<a class="btn-like ${ comment.myLike == 'L' ? 'on' : '' }"
									   href="${pageContext.request.contextPath}/comment/like.do?no=${ comment.no }&type=L&animeNo=${ anime.no }&page=${ currentPage }">좋아요 ${ comment.likeCnt }</a>
									<a class="btn-like ${ comment.myLike == 'D' ? 'on' : '' }"
									   href="${pageContext.request.contextPath}/comment/like.do?no=${ comment.no }&type=D&animeNo=${ anime.no }&page=${ currentPage }">싫어요 ${ comment.dislikeCnt > 0 ? '-' : '' }${ comment.dislikeCnt }</a>
								</div>

								<%-- 답글 입력칸 : 로그인했을 때 원댓글에만 있고, 처음에는 숨겨 두었다가 [답글]을 누르면 보여 준다 --%>
								<%-- 원댓글 번호(parentNo)를 같이 보낸다. 돌아갈 애니 번호(animeNo)는 원댓글이 없을 때만 쓴다 --%>
								<c:if test="${ not empty sessionScope.loginUser and comment.parentNo == 0 }">
									<form class="comment-form reply-form" id="replyForm${ comment.no }"
									      action="${pageContext.request.contextPath}/comment/reply.do" method="post">
										<input type="hidden" name="parentNo" value="${ comment.no }">
										<input type="hidden" name="animeNo" value="${ anime.no }">
										<textarea name="content" rows="2" maxlength="500" required
										          placeholder="답글을 입력하세요... (500자까지)"></textarea>
										<button type="submit">답글 등록</button>
									</form>
								</c:if>
							</li>
						</c:forEach>
					</ul>

					<%-- 페이지 번호 (원댓글 10개씩) : 한 페이지뿐이면 보여 주지 않는다 --%>
					<%-- 1부터 전체 페이지 수(totalPage)까지 번호를 만들고, 지금 페이지에는 on 클래스를 붙여 빨간색으로 보여 준다 --%>
					<%-- 주소 끝의 #comments로 화면 맨 위가 아니라 댓글 자리로 바로 간다 --%>
					<c:if test="${ totalPage > 1 }">
						<div class="page-nav">
							<c:forEach var="i" begin="1" end="${ totalPage }">
								<a class="${ i == currentPage ? 'on' : '' }"
								   href="${pageContext.request.contextPath}/anime/detail.do?no=${ anime.no }&page=${ i }#comments">${ i }</a>
							</c:forEach>
						</div>
					</c:if>
				</c:otherwise>
			</c:choose>
		</div>
	</section>

	<footer>
		<jsp:include page="/include/footer.jsp" />
	</footer>

	<script>
		// [← 뒤로 가기]를 누르면 브라우저의 뒤로 가기와 똑같이 바로 전 화면으로 돌아간다
		document.addEventListener('DOMContentLoaded', function() {

			let backBtn = document.querySelector('#backBtn')

			backBtn.addEventListener('click', function() {
				history.back()
			})

			// [답글]을 누르면 그 댓글 아래의 답글 입력칸을 보여 주고, 한 번 더 누르면 숨긴다
			// (답글 버튼도 댓글마다 있으므로 for문으로 하나씩 이벤트를 단다)
			let replyBtns = document.querySelectorAll('.btn-reply')

			for(let i = 0; i < replyBtns.length; i++) {
				replyBtns[i].addEventListener('click', function() {

					let no = this.getAttribute('data-no')
					let replyForm = document.querySelector('#replyForm' + no)

					if(replyForm.style.display == 'flex') {
						replyForm.style.display = 'none'
					} else {
						replyForm.style.display = 'flex'
						replyForm.querySelector('textarea').focus()		// 바로 쓸 수 있게 입력칸에 커서를 둔다
					}
				})
			}

			// [삭제]를 누르면 확인 창을 띄우고, [확인]을 누를 때만 삭제 요청을 보낸다
			// (삭제 버튼은 댓글마다 있으므로 for문으로 하나씩 이벤트를 단다)
			let deleteBtns = document.querySelectorAll('.btn-delete')

			for(let i = 0; i < deleteBtns.length; i++) {
				deleteBtns[i].addEventListener('click', function() {

					// 원댓글이면 달린 답글도 같이 지워진다는 것을 알려 준다
					let msg = '댓글을 삭제하시겠습니까? (답글도 함께 삭제됩니다)'
					if(this.getAttribute('data-reply') == 'true') {
						msg = '답글을 삭제하시겠습니까?'
					}

					if(confirm(msg)) {
						let no = this.getAttribute('data-no')
						location.href = '${pageContext.request.contextPath}/comment/delete.do?no=' + no + '&animeNo=${ anime.no }&page=${ currentPage }'
					}
				})
			}
		})
	</script>
</body>
</html>
