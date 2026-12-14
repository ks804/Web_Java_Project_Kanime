package kr.ac.kopo.util;

/**
 * 금지어 검사 (금지어 차단)
 * 댓글·답글을 등록하거나 수정할 때 내용에 금지어가 들어 있는지 확인한다 (관리자도 같다)
 * 금지어를 더하거나 빼려면 아래 배열을 고치고 서버를 다시 시작한다
 */
public class BannedWord {

	// 금지어 목록 (영어는 소문자로 적는다)
	// 띄어쓰기를 무시하고 찾으므로, 멀쩡한 말에 자주 들어 있는 단어는 넣지 않는다
	// (예: '보지'는 '아직 보지 않았다', '자지'는 '자지 않고 정주행'에 들어 있다)
	// '금지어테스트'는 발표·시험 때 쓰려고 넣은 단어다
	private static final String[] WORDS = {
		// 욕설 ('ㅄ'은 ㅂ과 ㅅ을 합친 한 글자다)
		"시발", "씨발", "씨팔", "ㅅㅂ", "ㅆㅂ", "병신", "ㅂㅅ", "ㅄ", "개새끼", "좆", "존나",
		"지랄", "썅", "미친놈", "미친년", "fuck", "shit",
		// 성적인 말
		"섹스", "쎅스", "포르노", "porn",
		// 시험용
		"금지어테스트"
	};

	/**
	 * 내용에 들어 있는 금지어를 찾는다
	 * 한글·영어만 남기고 나머지(띄어쓰기, 줄바꿈, 숫자, 기호)는 지운 뒤에 찾으므로
	 * '시 발', '시1발', '시.발', 'FUCK'도 걸린다
	 * 자음·모음(ㄱ~ㅣ)까지 뺀 글로도 한 번 더 찾으므로 '시ㅅ발', '시ㅋㅋ발'도 걸린다
	 * @return 처음 찾은 금지어 (금지어가 없으면 null)
	 */
	public static String find(String content) {

		// 1. 한 글자씩 보면서 금지어를 찾을 글 두 개를 만든다
		//    text       : 한글(완성된 글자, ㄱ~ㅣ)과 영어만 남긴 글 → 'ㅅㅂ' 같은 자음 금지어를 찾는다
		//    textNoJamo : 위에서 자음·모음(ㄱ~ㅣ)까지 뺀 글 → '시ㅅ발'처럼 자음·모음을 끼워 넣은 것을 찾는다
		//    (띄어쓰기·줄바꿈·숫자·기호는 두 글 모두에서 빠진다)
		String text = "";
		String textNoJamo = "";
		for(int i = 0; i < content.length(); i++) {
			char ch = content.charAt(i);
			if(ch >= 'ㄱ' && ch <= 'ㅣ') {
				// 자음·모음은 text에만 넣는다
				text += ch;
			} else if((ch >= '가' && ch <= '힣') || (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
				// 완성된 한글 글자와 영어는 두 글 모두에 넣는다
				text += ch;
				textNoJamo += ch;
			}
		}

		// 영어는 소문자로 바꾼다 (금지어 목록의 영어는 소문자)
		text = text.toLowerCase();
		textNoJamo = textNoJamo.toLowerCase();

		// 2. 금지어를 하나씩 꺼내서 두 글 중 하나에라도 들어 있는지 확인한다
		for(int i = 0; i < WORDS.length; i++) {
			if(text.contains(WORDS[i]) || textNoJamo.contains(WORDS[i])) {
				return WORDS[i];
			}
		}

		// 3. 끝까지 없으면 null
		return null;
	}
}
