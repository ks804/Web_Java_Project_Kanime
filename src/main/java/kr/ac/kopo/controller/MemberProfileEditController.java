package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import kr.ac.kopo.member.service.MemberService;
import kr.ac.kopo.member.service.MemberServiceImpl;
import kr.ac.kopo.member.vo.MemberVO;
import kr.ac.kopo.util.BannerColor;
import kr.ac.kopo.util.PhotoUpload;

/**
 * 프로필 꾸미기 저장 (프로필 꾸미기 화면에서 [저장]을 누르면 사진 파일과 함께 post로 온다) (F-27)
 * 사진 확인·저장·삭제는 추천 게시판(F-25)과 같은 util/PhotoUpload를 쓴다
 * 로그인하지 않은 요청은 DispatcherServlet이 먼저 로그인 화면으로 보낸다
 */
public class MemberProfileEditController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {

		request.setCharacterEncoding("utf-8");

		// 1. 사진 두 장 꺼내기 (프로필 사진, 배너 사진)
		//    서버 한도(사진 한 장 5MB)보다 크면 getPart에서 오류가 나고 다른 값도 읽지 못하므로 바로 안내한다
		Part profilePhoto = null;
		Part bannerPhoto = null;
		try {
			profilePhoto = request.getPart("profilePhoto");
			bannerPhoto = request.getPart("bannerPhoto");
		} catch(IllegalStateException e) {
			request.setAttribute("errorMsg", "사진은 5MB까지 올릴 수 있습니다.");
			return "/member/profileError.jsp";
		}

		// 2. 파라미터 추출 (배너 색, '사진 삭제' 체크박스 두 개 : 체크하면 "Y", 안 하면 null)
		String bannerColor = request.getParameter("bannerColor");
		String deleteProfilePhoto = request.getParameter("deleteProfilePhoto");
		String deleteBannerPhoto = request.getParameter("deleteBannerPhoto");

		// 3. 입력 확인 : 배너 색은 정해 둔 8개 중 하나여야 하고, 고른 사진은 크기·종류를 확인한다
		String errorMsg = null;
		if(!BannerColor.isColor(bannerColor)) {
			errorMsg = "배너 색을 골라 주세요.";
		}
		if(errorMsg == null && PhotoUpload.isSelected(profilePhoto)) {
			errorMsg = PhotoUpload.check(profilePhoto);
		}
		if(errorMsg == null && PhotoUpload.isSelected(bannerPhoto)) {
			errorMsg = PhotoUpload.check(bannerPhoto);
		}

		// 문제가 있으면 저장하지 않고, 안내 후 프로필 꾸미기 화면으로 돌아간다
		if(errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			return "/member/profileError.jsp";
		}

		// 4. 지금 프로필 조회 (원래 사진 파일 이름을 알아야 바꾼 뒤에 지울 수 있다)
		HttpSession session = request.getSession();
		MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

		MemberService memberService = new MemberServiceImpl();
		MemberVO member = memberService.getMemberById(loginUser.getId());

		// 5. 사진 정하기 (추천 글 수정과 같은 규칙)
		//    새 사진을 골랐으면       → 새 사진을 저장하고, 원래 사진 파일은 DB를 고친 뒤 지운다
		//    '사진 삭제'에 체크했으면 → 사진 없음(null), 원래 사진 파일은 DB를 고친 뒤 지운다
		//    둘 다 아니면             → 원래 사진 그대로
		//    두 장을 같은 순간에 저장하면 이름(아이디_시간)이 겹칠 수 있어서, 이름 앞에 _profile·_banner를 붙인다
		String folder = request.getServletContext().getRealPath("/upload");

		String oldProfilePhoto = member.getProfilePhoto();
		String newProfilePhoto = oldProfilePhoto;
		if(PhotoUpload.isSelected(profilePhoto)) {
			newProfilePhoto = PhotoUpload.save(profilePhoto, folder, loginUser.getId() + "_profile");
		} else if("Y".equals(deleteProfilePhoto)) {
			newProfilePhoto = null;
		}

		String oldBannerPhoto = member.getBannerPhoto();
		String newBannerPhoto = oldBannerPhoto;
		if(PhotoUpload.isSelected(bannerPhoto)) {
			newBannerPhoto = PhotoUpload.save(bannerPhoto, folder, loginUser.getId() + "_banner");
		} else if("Y".equals(deleteBannerPhoto)) {
			newBannerPhoto = null;
		}

		// 6. DB 수정
		member.setProfilePhoto(newProfilePhoto);
		member.setBannerPhoto(newBannerPhoto);
		member.setBannerColor(bannerColor);
		memberService.modifyProfile(member);

		// 7. 사진이 바뀌었거나 지워졌으면 원래 사진 파일 삭제
		if(oldProfilePhoto != null && !oldProfilePhoto.equals(newProfilePhoto)) {
			PhotoUpload.delete(folder, oldProfilePhoto);
		}
		if(oldBannerPhoto != null && !oldBannerPhoto.equals(newBannerPhoto)) {
			PhotoUpload.delete(folder, oldBannerPhoto);
		}

		// 8. 알림 창(alert) 없이 내 정보 화면으로 redirect (맨 위 프로필 카드에 바뀐 모습이 보인다)
		return "redirect:/member/myInfo.do";
	}
}
