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
 * 추천 글 작성 처리 (작성 화면에서 post로 보낸다)
 * 사진 파일이 같이 오므로 작성 화면의 form은 enctype="multipart/form-data"로 보낸다
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class RecommendWriteController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 사진 꺼내기 (getPart : multipart로 온 파일 하나를 꺼낸다. 사진을 고르지 않았으면 크기 0인 part가 온다)
		//    보낸 내용이 서버 한도(DispatcherServlet의 @MultipartConfig)보다 크면 서버가 읽다가 멈추고 여기서 오류가 난다
		//    그때는 제목·내용도 읽지 못했으므로 다른 확인 없이 바로 안내한다
		Part photo = null;
		try {
			photo = request.getPart("photo");
		} catch(IllegalStateException e) {
			request.setAttribute("errorMsg", "사진은 5MB까지 올릴 수 있습니다.");
			return "/recommend/writeError.jsp";
		}

		// 2. 파라미터 추출 (제목, 내용)
		//    앞뒤 공백은 지우고, 내용의 줄바꿈 \r\n(2글자)은 \n(1글자)으로 바꿔서 입력칸의 1000자 제한과 맞춘다
		String title = request.getParameter("title");
		String content = request.getParameter("content");

		if(title != null) {
			title = title.trim();
		}
		if(content != null) {
			content = content.replace("\r\n", "\n").trim();
		}

		// 3. 입력 확인
		String errorMsg = null;
		if(title == null || title.equals("") || content == null || content.equals("")) {
			errorMsg = "제목과 내용을 입력해 주세요.";
		} else if(title.length() > 100) {
			errorMsg = "제목은 100자까지 쓸 수 있습니다.";
		} else if(content.length() > 1000) {
			errorMsg = "내용은 1000자까지 쓸 수 있습니다.";
		}

		// 4. 금지어 확인 (댓글과 같은 BannedWord로 제목과 내용을 따로 검사한다)
		if(errorMsg == null) {
			String bannedWord = BannedWord.find(title);
			if(bannedWord == null) {
				bannedWord = BannedWord.find(content);
			}
			if(bannedWord != null) {
				errorMsg = "사용할 수 없는 단어가 들어 있습니다. (" + bannedWord + ")";
			}
		}

		// 5. 사진을 골랐으면 크기(5MB)와 종류(jpg, png, gif) 확인
		if(errorMsg == null && PhotoUpload.isSelected(photo)) {
			errorMsg = PhotoUpload.check(photo);
		}

		// 문제가 있으면 저장하지 않고, 안내 후 작성 화면으로 돌아간다 (뒤로 가기라서 제목·내용이 남는다)
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/recommend/writeError.jsp";
		}

		// 6. 사진 저장 : 모든 확인이 끝난 뒤에 upload 폴더에 저장한다 (사진을 고르지 않았으면 null)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		String photoName = null;
		if(PhotoUpload.isSelected(photo)) {
			String folder = request.getServletContext().getRealPath("/upload");
			photoName = PhotoUpload.save(photo, folder, loginUser.getId());
		}

		// 7. 작성자는 입력받지 않고 로그인한 회원의 아이디로 정한다
		RecommendVO recommend = new RecommendVO();
		recommend.setTitle(title);
		recommend.setContent(content);
		recommend.setPhoto(photoName);
		recommend.setWriter(loginUser.getId());

		// 8. DB 저장
		RecommendService recommendService = new RecommendServiceImpl();
		recommendService.addRecommend(recommend);

		// 9. 알림 없이 추천 게시판 목록으로 redirect (새 글이 1페이지 맨 위에 보인다)
		return "redirect:/recommend/list.do";
	}
}
