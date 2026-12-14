-- =====================================================
-- F-20 페이지 나누기 확인용 테스트 댓글
-- 2번 애니에 admin 계정으로 원댓글 23개를 넣는다 → 3페이지
--   오래된 쪽부터 10개씩 묶고 남는 최신 댓글이 1페이지가 된다
--   1페이지 : '페이지 댓글 23~21' (3개) / 2페이지 : '20~11' (10개) / 3페이지 : '10~1' (10개)
-- admin 계정이 있어야 한다 (아이디가 다르면 바꿔서 실행)
-- 나중에 지우기 쉽도록 내용 앞에 [테스트]를 붙였다
-- =====================================================

-- 1. 원댓글 23개 한꺼번에 넣기
--    connect by level <= 23 은 dual에서 1~23까지 23줄을 만들어 주는 Oracle 문법이다
--    줄마다 시퀀스 번호를 하나씩 받아서 '[테스트] 페이지 댓글 1' ~ '[테스트] 페이지 댓글 23'으로 저장한다
insert into t_comment(no, anime_no, member_id, content)
select seq_t_comment_no.nextval, 2, 'admin', '[테스트] 페이지 댓글 ' || level
  from dual
connect by level <= 23;

commit;

-- 확인 : 2번 애니의 원댓글 수 (다른 댓글이 없었으면 23)
select count(*) from t_comment where anime_no = 2 and parent_no is null;

-- 확인 : 2번 애니의 원댓글을 최신순으로 (위에서 3개가 1페이지, 그다음 10개가 2페이지, 마지막 10개가 3페이지)
select no, content
  from t_comment
 where anime_no = 2 and parent_no is null
 order by no desc;


-- [테스트 댓글 지우기] 필요 없어지면 아래 주석을 풀고 실행한다
-- (원댓글을 지우면 거기에 단 답글과 좋아요/싫어요도 같이 지워진다 : on delete cascade)
-- delete from t_comment where content like '[테스트] 페이지 댓글%';
-- commit;
