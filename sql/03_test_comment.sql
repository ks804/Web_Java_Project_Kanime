-- =====================================================
-- F-06 내 정보 확인용 테스트 댓글 (댓글 쓰기 기능은 F-10에서 만든다)
-- F-01·F-04에서 만든 test01, admin 계정이 있어야 한다 (아이디가 다르면 바꿔서 실행)
-- 나중에 지우기 쉽도록 내용 앞에 [테스트]를 붙였다
-- =====================================================

-- 1. test01이 '2.5 차원의 유혹'(1번)에 쓴 댓글 + admin의 좋아요
insert into t_comment(no, anime_no, member_id, content)
 values(seq_t_comment_no.nextval, 1, 'test01', '[테스트] 첫 번째 댓글입니다.');

insert into t_comment_like(comment_no, member_id, like_type)
 values(seq_t_comment_no.currval, 'admin', 'L');

-- 2. test01이 '86:에이티식스'(4번)에 쓴 댓글 + admin의 싫어요
insert into t_comment(no, anime_no, member_id, content)
 values(seq_t_comment_no.nextval, 4, 'test01', '[테스트] 두 번째 댓글입니다.');

insert into t_comment_like(comment_no, member_id, like_type)
 values(seq_t_comment_no.currval, 'admin', 'D');

commit;

-- 확인 : test01의 댓글 2개가 최신순으로 나와야 한다
select c.no, a.title, c.content, c.reg_date
  from t_comment c, t_anime a
 where c.anime_no = a.no
   and c.member_id = 'test01'
 order by c.no desc;

-- 확인 : 좋아요('L') 1개, 싫어요('D') 1개
select * from t_comment_like;


-- [테스트 댓글 지우기] 필요 없어지면 아래 주석을 풀고 실행한다
-- (댓글을 지우면 좋아요/싫어요도 같이 지워진다 : on delete cascade)
-- delete from t_comment where content like '[테스트]%';
-- commit;
