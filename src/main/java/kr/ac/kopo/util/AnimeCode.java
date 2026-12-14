package kr.ac.kopo.util;

/**
 * 애니 장르·등급 목록
 * 애니 목록의 검색 필터와 애니 등록·수정 화면이 같은 목록을 쓰도록 한 곳에 적어 둔다
 * (명세서의 장르 11개, 등급 16개)
 */
public class AnimeCode {

	// 장르 11개 : 애니의 genre에는 이 이름들을 쉼표와 공백(', ')으로 이어서 저장한다
	public static final String[] GENRES = { "판타지/SF", "액션", "일상", "코미디", "로맨스", "스포츠",
	                                        "학원", "추리/미스터리", "공포/스릴러", "드라마", "음악" };

	// 등급 16개
	public static final String[] GRADES = { "S+", "S", "S-", "A+", "A", "A-", "B+", "B", "B-",
	                                        "C+", "C", "C-", "D+", "D", "D-", "논외" };

	/**
	 * 등록·수정 화면에서 고른 장르들을 '판타지/SF, 액션, 드라마'처럼 이어 붙인다
	 * 순서는 위 목록 순서로 맞추고, 목록에 없는 값은 버린다
	 * @return 이어 붙인 장르 (하나도 고르지 않았으면 빈 문자열 "")
	 */
	public static String joinGenre(String[] selected) {

		String genre = "";

		// 1. 체크박스를 하나도 고르지 않으면 파라미터가 아예 없어서 null이다
		if(selected == null) {
			return genre;
		}

		// 2. 목록의 장르를 하나씩 보면서, 화면에서 고른 값 중에 같은 것이 있으면 붙인다
		for(int i = 0; i < GENRES.length; i++) {
			for(int j = 0; j < selected.length; j++) {
				if(GENRES[i].equals(selected[j])) {
					// 두 번째 장르부터는 앞에 ', '를 붙인다
					if(!genre.equals("")) {
						genre += ", ";
					}
					genre += GENRES[i];
					break;
				}
			}
		}

		return genre;
	}

	/**
	 * 목록에 있는 등급인지 확인한다 (화면에서 고르지 않았거나 없는 등급이면 false)
	 */
	public static boolean isGrade(String grade) {
		for(int i = 0; i < GRADES.length; i++) {
			if(GRADES[i].equals(grade)) {
				return true;
			}
		}
		return false;
	}
}
