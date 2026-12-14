package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recommend.service.RecommendService;
import kr.ac.kopo.recommend.service.RecommendServiceImpl;
import kr.ac.kopo.recommend.vo.RecommendVO;

/**
 * 추천 글 수정 화면 (updateForm.do?no=3)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 작성자 본인과 관리자만 쓸 수 있다
 */
public class RecommendUpdateFormController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (글 번호)
		int no = toNumber(request.getParameter("no"));

		// 2. 글 조회 : 없는 번호이면 알림 후 목록으로
		RecommendService recommendService = new RecommendServiceImpl();
		RecommendVO recommend = recommendService.getRecommendByNo(no);

		if(recommend == null) {
			request.setAttribute("msg", "해당 글을 찾을 수 없습니다.");
			request.setAttribute("url", "/recommend/list.do");
			return "/recommend/result.jsp";
		}

		// 3. 작성자 본인이거나 관리자인지 확인 (버튼을 숨긴 것과 별개로 서버에서 다시 확인)
		//    아니면 알림 후 원래 보던 글로 돌아간다
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!loginUser.getId().equals(recommend.getWriter()) && !"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("url", "/recommend/detail.do?no=" + no);
			return "/recommend/result.jsp";
		}

		// 4. 입력칸에 기존 제목·내용·사진을 채우려고 공유영역에 등록 (recommend가 있으면 입력 화면이 '수정'이 된다)
		request.setAttribute("recommend", recommend);

		return "/recommend/writeForm.jsp";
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
