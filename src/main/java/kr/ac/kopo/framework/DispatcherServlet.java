package kr.ac.kopo.framework;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.alarm.service.AlarmService;
import kr.ac.kopo.alarm.service.AlarmServiceImpl;
import kr.ac.kopo.controller.Controller;
import kr.ac.kopo.member.vo.MemberVO;

/**
 * 모든 *.do 요청을 제일 먼저 받는 서블릿
 * 로그인이 필요한 URI인지 먼저 확인하고,
 * URI에 맞는 Controller를 찾아 실행한 뒤 Controller가 돌려준 JSP로 forward한다
 * Controller가 "redirect:/주소"를 돌려주면 forward 대신 그 주소로 redirect한다
 * forward하기 전에는 로그인한 회원의 읽지 않은 알림 수를 alarmCount로 담는다 (F-26 상단 메뉴의 '알림 3')
 *
 * @MultipartConfig : 파일이 같이 오는 요청(form의 enctype="multipart/form-data")을 받을 수 있게 한다 (F-25 추천 게시판 사진)
 *   이것을 붙여야 Controller에서 request.getPart("photo")로 파일을 꺼낼 수 있다
 *   파일 하나는 5MB까지 받는다 (넘으면 getPart에서 오류가 나고, Controller가 안내 문구를 띄운다)
 *   요청 전체는 11MB까지 받는다 : 프로필 꾸미기(F-27)는 사진 두 장(프로필·배너)을 한 번에 보내서 5MB + 5MB + 글자 값
 *   모든 *.do 요청이 이 서블릿 하나로 들어오므로 여기에 붙인다 (파일이 없는 보통 요청에는 영향이 없다)
 */
@WebServlet("*.do")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 11 * 1024 * 1024)
public class DispatcherServlet extends HttpServlet {

	private HandlerMapping mappings;

	// 로그인해야 쓸 수 있는 URI 목록
	private List<String> loginUriList;

	@Override
	public void init(ServletConfig config) throws ServletException {
		mappings = new HandlerMapping();

		// 로그인이 필요한 기능을 만들 때마다 여기에 URI를 추가한다
		// (관리자인지·작성자 본인인지는 여기서 보지 않고, 공지 관리·애니 정보 관리·전체 댓글 초기화·추천 글 수정/삭제 Controller가 각자 다시 확인한다)
		loginUriList = new ArrayList<String>();
		loginUriList.add("/member/myInfo.do");			// 내 정보
		loginUriList.add("/member/logout.do");			// 로그아웃
		loginUriList.add("/member/nicknameForm.do");	// 닉네임 변경 화면
		loginUriList.add("/member/nickname.do");		// 닉네임 변경
		loginUriList.add("/member/withdrawForm.do");	// 회원 탈퇴 화면
		loginUriList.add("/member/withdraw.do");		// 회원 탈퇴
		loginUriList.add("/member/profileEditForm.do");	// 프로필 꾸미기 화면
		loginUriList.add("/member/profileEdit.do");		// 프로필 꾸미기 저장
		loginUriList.add("/comment/write.do");			// 댓글 작성
		loginUriList.add("/comment/updateForm.do");		// 댓글 수정 화면
		loginUriList.add("/comment/update.do");			// 댓글 수정
		loginUriList.add("/comment/delete.do");			// 댓글 삭제
		loginUriList.add("/comment/reply.do");			// 답글 작성
		loginUriList.add("/comment/like.do");			// 좋아요/싫어요
		loginUriList.add("/comment/resetForm.do");		// 전체 댓글 초기화 화면 (관리자)
		loginUriList.add("/comment/reset.do");			// 전체 댓글 초기화 (관리자)
		loginUriList.add("/notice/writeForm.do");		// 공지 작성 화면 (관리자)
		loginUriList.add("/notice/write.do");			// 공지 작성 (관리자)
		loginUriList.add("/notice/updateForm.do");		// 공지 수정 화면 (관리자)
		loginUriList.add("/notice/update.do");			// 공지 수정 (관리자)
		loginUriList.add("/notice/delete.do");			// 공지 삭제 (관리자)
		loginUriList.add("/anime/writeForm.do");		// 애니 등록 화면 (관리자)
		loginUriList.add("/anime/write.do");			// 애니 등록 (관리자)
		loginUriList.add("/anime/updateForm.do");		// 애니 정보 수정 화면 (관리자)
		loginUriList.add("/anime/update.do");			// 애니 정보 수정 (관리자)
		loginUriList.add("/favorite/form.do");			// 최애 애니 고르기 화면
		loginUriList.add("/favorite/add.do");			// 최애 애니 추가
		loginUriList.add("/favorite/delete.do");		// 최애 애니 빼기
		loginUriList.add("/recommend/writeForm.do");	// 추천 글 작성 화면
		loginUriList.add("/recommend/write.do");		// 추천 글 작성
		loginUriList.add("/recommend/updateForm.do");	// 추천 글 수정 화면 (작성자·관리자)
		loginUriList.add("/recommend/update.do");		// 추천 글 수정 (작성자·관리자)
		loginUriList.add("/recommend/delete.do");		// 추천 글 삭제 (작성자·관리자)
		loginUriList.add("/alarm/list.do");				// 알림 화면
		loginUriList.add("/alarm/read.do");				// 알림 하나 읽기
		loginUriList.add("/alarm/readAll.do");			// 알림 모두 읽음
		loginUriList.add("/alarm/deleteRead.do");		// 읽은 알림 지우기
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. 요청 URI에서 컨텍스트 경로(/Web_Java_Project_Kanime)를 뺀다
		String context = request.getContextPath();

		String uri = request.getRequestURI();
		uri = uri.substring(context.length());

		System.out.println("요청 URI : " + uri);

		try {
			String callPage = null;

			// 2. 로그인이 필요한 URI인데 세션에 loginUser가 없으면
			//    Controller를 실행하지 않고 '로그인이 필요합니다' 안내 화면으로 보낸다
			HttpSession session = request.getSession();

			if(loginUriList.contains(uri) && session.getAttribute("loginUser") == null) {
				callPage = "/member/needLogin.jsp";
			} else {
				// 3. URI에 맞는 Controller를 찾아 실행하고, 이동할 JSP 주소 받기
				Controller control = mappings.getController(uri);

				// HandlerMapping에 등록되지 않은 주소(오타 등)이면 Controller가 없다(null)
				// 500 오류 대신 404(페이지를 찾을 수 없음) 화면을 보여 주고 끝낸다
				if(control == null) {
					response.sendError(HttpServletResponse.SC_NOT_FOUND);
					return;
				}

				callPage = control.handleRequest(request, response);
			}

			// 4. 이동하기
			//    Controller가 "redirect:/주소"를 돌려주면 브라우저가 그 주소로 새로 요청하게 하고(redirect),
			//    그 밖에는 돌려준 JSP로 forward 한다
			if(callPage.startsWith("redirect:")) {
				callPage = callPage.substring("redirect:".length());
				response.sendRedirect(request.getContextPath() + callPage);
			} else {
				// 5. 상단 메뉴의 '알림 3'처럼 읽지 않은 알림 수를 보여 주려고, 화면(JSP)으로 가기 전에 한 번 센다 (F-26)
				//    모든 화면이 topMenu.jsp를 include하므로 Controller마다 쓰지 않고 여기서 한 번만 한다
				//    getSession(false) : 세션이 없으면 새로 만들지 않고 null을 준다
				//    (회원 탈퇴처럼 Controller가 세션을 끝낸 경우에는 세지 않는다)
				HttpSession nowSession = request.getSession(false);
				if(nowSession != null && nowSession.getAttribute("loginUser") != null) {
					MemberVO loginUser = (MemberVO) nowSession.getAttribute("loginUser");
					AlarmService alarmService = new AlarmServiceImpl();
					request.setAttribute("alarmCount", alarmService.getUnreadCount(loginUser.getId()));
				}

				RequestDispatcher dispatcher = request.getRequestDispatcher(callPage);
				dispatcher.forward(request, response);
			}

		} catch(Exception e) {
			e.printStackTrace();
			throw new ServletException(e);
		}
	}
}
