-- =====================================================
-- F-11 댓글 목록 확인용 테스트 답글 (답글 쓰기 기능은 F-13에서 만든다)
-- 03_test_comment.sql을 먼저 실행해 두어야 한다 (test01, admin 계정과 [테스트] 첫 번째 댓글이 필요)
-- 나중에 지우기 쉽도록 내용 앞에 [테스트]를 붙였다
--
-- 실행 후 '2.5 차원의 유혹'(1번) 상세 화면의 댓글 순서는 아래처럼 나와야 한다
--   관리자   [테스트] 관리자가 쓴 원댓글입니다.        ← 가장 최근 원댓글이 맨 위
--   test01   [테스트] 첫 번째 댓글입니다.               (좋아요 1)
--     ↳ 관리자 [테스트] 첫 번째 댓글의 답글입니다.      ← 답글은 원댓글 아래, 오래된 순
--     ↳ test01 [테스트] 첫 번째 댓글의 두 번째 답글입니다.
-- (F-10에서 1번 애니에 직접 쓴 댓글이 있으면 쓴 시간 순서에 맞춰 사이에 끼어 보인다)
-- =====================================================

-- 1. admin이 test01의 '[테스트] 첫 번째 댓글'에 답글 (parent_no = 원댓글 번호, anime_no = 원댓글과 같은 1번)
insert into t_comment(no, anime_no, member_id, content, parent_no)
 values(seq_t_comment_no.nextval, 1, 'admin', '[테스트] 첫 번째 댓글의 답글입니다.',
        (select no from t_comment where content = '[테스트] 첫 번째 댓글입니다.'));

-- 2. test01이 같은 원댓글에 두 번째 답글
insert into t_comment(no, anime_no, member_id, content, parent_no)
 values(seq_t_comment_no.nextval, 1, 'test01', '[테스트] 첫 번째 댓글의 두 번째 답글입니다.',
        (select no from t_comment where content = '[테스트] 첫 번째 댓글입니다.'));

-- 3. admin이 1번 애니에 새 원댓글 (가장 최근 원댓글이라 목록 맨 위에 와야 한다)
insert into t_comment(no, anime_no, member_id, content)
 values(seq_t_comment_no.nextval, 1, 'admin', '[테스트] 관리자가 쓴 원댓글입니다.');

commit;

-- 확인 : 1번 애니의 댓글을 화면과 같은 순서로 (답글은 PARENT_NO에 원댓글 번호가 있다)
select no, member_id, content, parent_no
  from t_comment
 where anime_no = 1
 order by nvl(parent_no, no) desc, no asc;


-- [테스트 댓글 지우기] 필요 없어지면 아래 주석을 풀고 실행한다
-- (원댓글을 지우면 답글과 좋아요/싫어요도 같이 지워진다 : on delete cascade)
-- delete from t_comment where content like '[테스트]%';
-- commit;
select * from t_comment_like;