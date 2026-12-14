package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.recommend.service.RecommendService;
import kr.ac.kopo.recommend.service.RecommendServiceImpl;
import kr.ac.kopo.recommend.vo.RecommendVO;
import kr.ac.kopo.util.BannedWord;
import kr.ac.kopo.util.PhotoUpload;

/**
 * 추천 글 수정 처리 (수정 화면에서 post로 보낸다, 작성과 같이 multipart/form-data)
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 * 작성자 본인과 관리자만 쓸 수 있다
 */
public class RecommendUpdateController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 사진 꺼내기 (작성과 같다 : 서버 한도보다 크면 다른 값도 읽지 못했으므로 바로 안내한다)
		Part photo = null;
		try {
			photo = request.getPart("photo");
		} catch(IllegalStateException e) {
			request.setAttribute("errorMsg", "사진은 5MB까지 올릴 수 있습니다.");
			return "/recommend/writeError.jsp";
		}

		// 2. 파라미터 추출 (글 번호, 제목, 내용, '사진 삭제' 체크박스 : 체크하면 "Y", 안 하면 null)
		int no = toNumber(request.getParameter("no"));
		String title = request.getParameter("title");
		String content = request.getParameter("content");
		String deletePhoto = request.getParameter("deletePhoto");

		if(title != null) {
			title = title.trim();
		}
		if(content != null) {
			content = content.replace("\r\n", "\n").trim();
		}

		// 3. 원래 글 조회 : 없는 번호이면 알림 후 목록으로
		RecommendService recommendService = new RecommendServiceImpl();
		RecommendVO recommend = recommendService.getRecommendByNo(no);

		if(recommend == null) {
			request.setAttribute("msg", "해당 글을 찾을 수 없습니다.");
			request.setAttribute("url", "/recommend/list.do");
			return "/recommend/result.jsp";
		}

		// 4. 작성자 본인이거나 관리자인지 확인 (수정 화면을 거치지 않고 바로 보낸 요청도 여기서 막는다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		if(!loginUser.getId().equals(recommend.getWriter()) && !"A".equals(loginUser.getRole())) {
			request.setAttribute("msg", "권한이 없습니다.");
			request.setAttribute("url", "/recommend/detail.do?no=" + no);
			return "/recommend/result.jsp";
		}

		// 5. 입력 확인 (작성과 같다)
		String errorMsg = null;
		if(title == null || title.equals("") || content == null || content.equals("")) {
			errorMsg = "제목과 내용을 입력해 주세요.";
		} else if(title.length() > 100) {
			errorMsg = "제목은 100자까지 쓸 수 있습니다.";
		} else if(content.length() > 1000) {
			errorMsg = "내용은 1000자까지 쓸 수 있습니다.";
		}

		if(errorMsg == null) {
			String bannedWord = BannedWord.find(title);
			if(bannedWord == null) {
				bannedWord = BannedWord.find(content);
			}
			if(bannedWord != null) {
				errorMsg = "사용할 수 없는 단어가 들어 있습니다. (" + bannedWord + ")";
			}
		}

		if(errorMsg == null && PhotoUpload.isSelected(photo)) {
			errorMsg = PhotoUpload.check(photo);
		}

		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/recommend/writeError.jsp";
		}

		// 6. 사진 정하기
		//    새 사진을 골랐으면       → 새 사진을 저장하고, 원래 사진 파일은 DB를 고친 뒤 지운다
		//    '사진 삭제'에 체크했으면 → 사진 없음(null), 원래 사진 파일은 DB를 고친 뒤 지운다
		//    둘 다 아니면             → 원래 사진 그대로
		String folder = request.getServletContext().getRealPath("/upload");
		String oldPhoto = recommend.getPhoto();
		String newPhoto = oldPhoto;

		if(PhotoUpload.isSelected(photo)) {
			newPhoto = PhotoUpload.save(photo, folder, loginUser.getId());
		} else if("Y".equals(deletePhoto)) {
			newPhoto = null;
		}

		// 7. DB 수정 (작성자는 바꾸지 않는다 : 관리자가 고쳐도 작성자는 처음 쓴 회원 그대로)
		recommend.setTitle(title);
		recommend.setContent(content);
		recommend.setPhoto(newPhoto);
		recommendService.modifyRecommend(recommend);

		// 8. 사진이 바뀌었거나 지워졌으면 원래 사진 파일 삭제
		if(oldPhoto != null && !oldPhoto.equals(newPhoto)) {
			PhotoUpload.delete(folder, oldPhoto);
		}

		// 9. 알림 없이 고친 글로 redirect
		return "redirect:/recommend/detail.do?no=" + no;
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
