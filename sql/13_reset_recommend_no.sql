-- =====================================================
-- F-25 추천 게시판 : 글 번호를 1번부터 다시 시작하기 (hr 계정에서 실행)
-- 글 번호는 시퀀스(seq_t_recommend_no)에서 받는다. 시퀀스는 글을 지워도 줄어들지 않고 계속 올라가므로,
-- 1~11번을 지운 뒤 새 글을 쓰면 12번부터 나온다.
-- 그래서 추천 글을 모두 지우고 시퀀스를 다시 만들어 1번부터 시작하게 한다.
-- 주의 : 지금 있는 추천 글이 모두 지워진다. 사진이 있던 글은 서버 upload 폴더에 사진 파일이 남는다
--        (화면에는 나오지 않는다. 파일까지 지우려면 2단계 전에 사이트에서 그 글을 삭제 버튼으로 지운다)
-- =====================================================

-- 1. 지금 있는 추천 글 확인 (지워질 글)
select no, title, photo, writer, reg_date
  from t_recommend
 order by no;


-- 2. 추천 글을 모두 지운다
--    t_recommend를 가리키는 테이블이 없어서 이것만 지우면 된다
delete from t_recommend;

commit;


-- 3. 시퀀스를 지우고 처음과 같게 다시 만든다 (10_create_recommend.sql과 같은 모양)
drop sequence seq_t_recommend_no;

create sequence seq_t_recommend_no nocache;


-- 4. 확인
--    추천 글 수는 0이어야 한다
select count(*) from t_recommend;

--    last_number가 1이면 다음 새 글이 1번이 된다
select sequence_name, last_number
  from user_sequences
 where sequence_name = 'SEQ_T_RECOMMEND_NO';
