package kr.ac.kopo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 모든 Controller가 구현하는 인터페이스
 * handleRequest()는 요청을 처리한 뒤 이동할 JSP 주소를 돌려준다
 */
public interface Controller {

	String handleRequest(HttpServletRequest request, HttpServletResponse response)
				throws Exception;
}
