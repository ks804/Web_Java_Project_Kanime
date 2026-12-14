-- =====================================================
-- F-15 공지 보기 확인용 테스트 공지 (공지 쓰기 기능은 F-16에서 만든다)
-- admin 계정이 있어야 한다 (아이디가 다르면 'admin'을 바꿔서 실행)
-- 나중에 지우기 쉽도록 제목 앞에 [테스트]를 붙였다
--
-- 실행 후 공지 목록은 아래 순서로 나와야 한다 (최신순)
--   [테스트] 사이트 점검 안내
--   [테스트] Kanime를 열었습니다 · 수정됨
-- =====================================================

-- 1. 수정한 공지 (mod_date에 날짜가 있으면 화면에 '· 수정됨'이 붙는다)
insert into t_notice(no, title, content, writer, mod_date)
 values(seq_t_notice_no.nextval, '[테스트] Kanime를 열었습니다',
        '애니 리뷰 사이트 Kanime를 열었습니다.', 'admin', sysdate);

-- 2. 수정하지 않은 공지
--    chr(10)은 줄바꿈이다 → 화면에서도 두 줄로 나와야 한다
--    <b>는 굵은 글씨가 되지 않고 글자 그대로 보여야 한다 (c:out 확인용)
insert into t_notice(no, title, content, writer)
 values(seq_t_notice_no.nextval, '[테스트] 사이트 점검 안내',
        '첫 번째 줄입니다.' || chr(10) || '두 번째 줄입니다. <b>굵은 글씨 아님</b>', 'admin');

commit;

-- 확인 : 공지 2개가 화면과 같은 순서로 나와야 한다
select no, title, writer, reg_date, mod_date
  from t_notice
 order by no desc;


-- [테스트 공지 지우기] 필요 없어지면 아래 주석을 풀고 실행한다
-- delete from t_notice where title like '[테스트]%';
-- commit;
