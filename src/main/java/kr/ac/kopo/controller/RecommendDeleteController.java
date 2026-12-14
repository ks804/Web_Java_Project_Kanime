package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recommend.service.RecommendService;
import kr.ac.kopo.recommend.service.RecommendServiceImpl;
import kr.ac.kopo.recommend.vo.RecommendVO;
import kr.ac.kopo.util.PhotoUpload;

/**
 * 추천 글 삭제 처리 (delete.do?no=3, 글 내용 화면에서 확인 창의 [확인]을 누르면 온다)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 작성자 본인과 관리자만 지울 수 있다
 */
public class RecommendDeleteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 파라미터 추출 (글 번호)
		int no = toNumber(request.getParameter("no"));

		// 2. 글 조회 : 없는 번호이면(이미 지운 글) 목록으로 redirect
		RecommendService recommendService = new RecommendServiceImpl();
		RecommendVO recommend = recommendService.getRecommendByNo(no);

		if(recommend == null) {
			return "redirect:/recommend/list.do";
		}

		// 3. 작성자 본인이거나 관리자인지 확인 (주소를 직접 입력한 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!loginUser.getId().equals(recommend.getWriter()) && !"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("url", "/recommend/detail.do?no=" + no);
			return "/recommend/result.jsp";
		}

		// 4. DB 삭제
		recommendService.removeRecommend(no);

		// 5. 사진이 있던 글이면 upload 폴더의 사진 파일도 삭제
		String folder = request.getServletContext().getRealPath("/upload");
		PhotoUpload.delete(folder, recommend.getPhoto());

		// 6. 알림 없이 추천 게시판 목록으로 redirect
		return "redirect:/recommend/list.do";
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
