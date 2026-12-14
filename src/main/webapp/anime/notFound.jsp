<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- 없는 애니 번호로 상세를 요청했을 때 (AnimeDetailController가 보낸다) --%>
<%-- 안내 후 애니 목록으로 이동한다 --%>
<script>
	alert('해당 애니메이션을 찾을 수 없습니다.')
	location.href = '${pageContext.request.contextPath}/anime/list.do'
</script>
