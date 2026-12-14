package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recommend.service.RecommendService;
import kr.ac.kopo.recommend.service.RecommendServiceImpl;
import kr.ac.kopo.recommend.vo.RecommendVO;

/**
 * 추천 글 내용 보기 (detail.do?no=3&page=1)
 * 로그인하지 않아도 볼 수 있다
 */
public class RecommendDetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (글 번호, [목록]을 누르면 돌아갈 목록 페이지)
		int no = toNumber(request.getParameter("no"));
		int page = toNumber(request.getParameter("page"));
		if(page < 1) {
			page = 1;
		}

		// 2. 글 조회 : 없는 번호이면 알림 후 목록으로
		RecommendService recommendService = new RecommendServiceImpl();
		RecommendVO recommend = recommendService.getRecommendByNo(no);

		if(recommend == null) {
			request.setAttribute("msg", "해당 글을 찾을 수 없습니다.");
			request.setAttribute("url", "/recommend/list.do");
			return "/recommend/result.jsp";
		}

		// 3. [수정][삭제] 버튼을 보여 줄지 정한다 : 로그인했고, 작성자 본인이거나 관리자이면 보여 준다
		//    (버튼을 숨기는 것과 별개로 수정·삭제 Controller에서 다시 확인한다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		boolean canEdit = false;
		if(loginUser != null) {
			if(loginUser.getId().equals(recommend.getWriter()) || "A".equals(loginUser.getRole())) {
				canEdit = true;
			}
		}

		// 4. 공유영역 등록
		request.setAttribute("recommend", recommend);
		request.setAttribute("page", page);
		request.setAttribute("canEdit", canEdit);

		return "/recommend/detail.jsp";
	}

	// 숫자가 아니거나 없으면 0 (0번 글은 없다)
	private int toNumber(String value) {
		try {
			return Integer.parseInt(value);
		} catch(NumberFormatException e) {
			return 0;
		}
	}
}
