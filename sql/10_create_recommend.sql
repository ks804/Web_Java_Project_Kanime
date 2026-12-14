-- =====================================================
-- F-25 추천 게시판 : 추천 글 테이블 만들기 (hr 계정에서 실행)
-- 한 번만 실행한다 (두 번 실행하면 이미 있는 테이블이라는 오류가 난다)
-- 01_create_tables.sql에도 같은 테이블을 넣어 두었으므로, 테이블을 새로 만든 경우에는 실행하지 않는다
-- =====================================================

-- [다시 만들 때만] 아래 주석을 풀고 먼저 실행한다 (처음에는 실행하지 않는다)
-- drop table t_recommend;
-- drop sequence seq_t_recommend_no;


-- 1. 추천 글 테이블 생성(t_recommend)
--    title    : 제목 (100자까지, 한글 한 글자가 3바이트라 300바이트)
--    content  : 내용 (1000자까지, 한글 1000자 = 3000바이트라 varchar2 최대 크기인 4000바이트로 만든다)
--    photo    : 사진 파일 이름 (사진 파일은 서버의 upload 폴더에 있다, 사진이 없으면 null)
--    writer   : 작성한 회원 아이디
--    mod_date : 수정하면 날짜를 넣는다 (화면에 '· 수정됨' 표시)
--    writer가 t_member를 가리키므로, 회원 탈퇴(F-18) 때 회원보다 먼저 지운다 (MemberWithdrawController)
create table t_recommend(
    no          number(5) primary key
    , title     varchar2(300) not null
    , content   varchar2(4000) not null
    , photo     varchar2(100)
    , writer    varchar2(12) not null references t_member(id)
    , reg_date  date default sysdate
    , mod_date  date
);

create sequence seq_t_recommend_no nocache;


-- 2. 확인 : 테이블과 시퀀스가 하나씩 나와야 한다
select table_name from user_tables where table_name = 'T_RECOMMEND';

select sequence_name from user_sequences where sequence_name = 'SEQ_T_RECOMMEND_NO';


-- 3. [글을 쓴 뒤 확인] 최신 글부터 작성자 닉네임과 함께 본다
-- select r.no, r.title, r.photo, m.nickname, r.reg_date, r.mod_date
--   from t_recommend r, t_member m
--  where r.writer = m.id
--  order by r.no desc;
