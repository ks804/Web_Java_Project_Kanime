package kr.ac.kopo.util;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.http.Part;

/**
 * 추천 게시판(F-25) 사진 파일 확인·저장·삭제
 * 사진 파일은 서버의 upload 폴더에 저장하고, DB(t_recommend.photo)에는 파일 이름만 저장한다
 * upload 폴더 위치는 Controller에서 request.getServletContext().getRealPath("/upload")로 구해서 넘겨준다
 */
public class PhotoUpload {

	// 사진 한 장 최대 크기 : 5MB (1MB = 1024 * 1024 바이트)
	public static final long MAX_SIZE = 5 * 1024 * 1024;

	// 올릴 수 있는 사진 확장자
	private static final String[] EXTENSIONS = { "jpg", "jpeg", "png", "gif" };

	/**
	 * 사진을 골랐는지 확인
	 * (사진을 고르지 않고 저장하면 크기가 0인 빈 파일 정보(part)가 온다)
	 */
	public static boolean isSelected(Part part) {
		return part != null && part.getSize() > 0;
	}

	/**
	 * 고른 사진의 크기와 종류 확인 : 문제가 있으면 안내 문구, 없으면 null
	 * (안내 문구는 alert('...') 안에 들어가므로 작은따옴표를 쓰지 않는다)
	 */
	public static String check(Part part) {

		// 1. 크기 확인
		if(part.getSize() > MAX_SIZE) {
			return "사진은 5MB까지 올릴 수 있습니다.";
		}

		// 2. 확장자 확인 (파일 이름 끝이 jpg, jpeg, png, gif 중 하나인지)
		String extension = getExtension(part.getSubmittedFileName());

		boolean allowed = false;
		for(int i = 0; i < EXTENSIONS.length; i++) {
			if(EXTENSIONS[i].equals(extension)) {
				allowed = true;
			}
		}

		// 3. 파일 종류 확인 (브라우저가 알려 준 종류가 image/로 시작하는지)
		String contentType = part.getContentType();
		if(contentType == null || !contentType.startsWith("image/")) {
			allowed = false;
		}

		if(!allowed) {
			return "사진은 jpg, png, gif 파일만 올릴 수 있습니다.";
		}

		return null;
	}

	/**
	 * 사진을 upload 폴더에 새 이름(아이디_지금시간.확장자)으로 저장하고, 저장한 파일 이름을 돌려준다
	 * 올린 파일 이름을 그대로 쓰면 다른 사람 사진과 이름이 겹치거나 이상한 글자가 들어갈 수 있어서 새 이름을 붙인다
	 *   예) user01_1733290000000.jpg
	 */
	public static String save(Part part, String folder, String memberId) throws IOException {

		// 1. upload 폴더가 없으면 만든다 (처음 사진을 올릴 때)
		File dir = new File(folder);
		if(!dir.exists()) {
			dir.mkdirs();
		}

		// 2. 새 파일 이름 만들기
		String fileName = memberId + "_" + System.currentTimeMillis() + "." + getExtension(part.getSubmittedFileName());

		// 3. 파일 저장
		part.write(folder + File.separator + fileName);

		return fileName;
	}

	/**
	 * upload 폴더의 사진 파일 삭제 (사진이 없거나 파일이 이미 없으면 아무것도 하지 않는다)
	 */
	public static void delete(String folder, String fileName) {

		if(fileName == null || fileName.equals("")) {
			return;
		}

		File file = new File(folder, fileName);
		if(file.exists()) {
			file.delete();
		}
	}

	// 파일 이름에서 마지막 점(.) 뒤의 확장자를 소문자로 꺼낸다 ("cat.PNG" → "png", 점이 없으면 "")
	private static String getExtension(String fileName) {

		if(fileName == null) {
			return "";
		}

		int dot = fileName.lastIndexOf(".");
		if(dot == -1) {
			return "";
		}

		return fileName.substring(dot + 1).toLowerCase();
	}
}
