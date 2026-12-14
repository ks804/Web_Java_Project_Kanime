package kr.ac.kopo.util;

/**
 * 프로필 배너 색 목록 (F-27 프로필 꾸미기)
 * 프로필 꾸미기 화면과 저장 처리가 같은 목록을 쓰도록 한 곳에 적어 둔다 (AnimeCode와 같은 방법)
 * DB(t_member.banner_color)에는 영어 이름(red, orange …)을 저장하고,
 * 화면에서는 kanime.css의 .banner-red, .banner-orange … 클래스로 실제 색을 칠한다
 */
public class BannerColor {

	// 저장하는 값 8개 (kanime.css의 클래스 이름 banner-값과 짝이 맞아야 한다)
	public static final String[] COLORS = { "red", "orange", "yellow", "green", "blue", "navy", "purple", "gray" };

	// 화면에 보여 줄 이름 8개 (위 목록과 같은 순서)
	public static final String[] NAMES = { "빨강", "주황", "노랑", "초록", "파랑", "남색", "보라", "회색" };

	/**
	 * 목록에 있는 색인지 확인한다 (고르지 않았거나 없는 색이면 false)
	 */
	public static boolean isColor(String color) {
		for(int i = 0; i < COLORS.length; i++) {
			if(COLORS[i].equals(color)) {
				return true;
			}
		}
		return false;
	}
}
