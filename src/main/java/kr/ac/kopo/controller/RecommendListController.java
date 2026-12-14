package kr.ac.kopo.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.kopo.recommend.service.RecommendService;
import kr.ac.kopo.recommend.service.RecommendServiceImpl;
import kr.ac.kopo.recommend.vo.RecommendVO;

/**
 * 추천 게시판 목록 (list.do?page=2)
 * 로그인하지 않아도 볼 수 있다. 최신 글부터 10개씩 페이지를 나눈다
 */
public class RecommendListController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		// 1. 전체 페이지 수 : 전체 글 수를 10으로 나누고, 남는 글이 있으면 한 페이지 더 (글이 없어도 1페이지)
		//    예) 글 23개 → 23 / 10 = 2, 남는 3개가 있어서 3페이지
		RecommendService recommendService = new RecommendServiceImpl();
		int totalCount = recommendService.getRecommendCount();

		int totalPage = totalCount / 10;
		if(totalCount % 10 != 0) {
			totalPage++;
		}
		if(totalPage == 0) {
			totalPage = 1;
		}

		// 2. 보여 줄 페이지 : 주소의 page 값
		//    없거나 숫자가 아니면 1페이지, 1보다 작으면 1페이지, 전체 페이지보다 크면 마지막 페이지
		int currentPage = 1;
		try {
			currentPage = Integer.parseInt(request.getParameter("page"));
		} catch(NumberFormatException e) {
			currentPage = 1;
		}

		if(currentPage < 1) {
			currentPage = 1;
		}
		if(currentPage > totalPage) {
			currentPage = totalPage;
		}

		// 3. 건너뛸 글 수 : 1페이지는 0개, 2페이지는 10개, 3페이지는 20개를 건너뛴다 (최신 글이 1페이지)
		int skip = (currentPage - 1) * 10;

		// 4. 그 페이지의 글 10개 조회
		List<RecommendVO> recommendList = recommendService.getRecommendList(skip);

		// 5. 공유영역 등록
		request.setAttribute("recommendList", recommendList);
		request.setAttribute("currentPage", currentPage);	// 지금 페이지 (글을 보고 [목록]을 누르면 이 페이지로 돌아온다)
		request.setAttribute("totalPage", totalPage);		// 전체 페이지 수 (페이지 번호를 1부터 여기까지 보여 준다)

		return "/recommend/list.jsp";
	}
}
