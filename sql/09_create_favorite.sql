-- =====================================================
-- F-24 최애 애니 : 최애 애니 테이블 만들기 (hr 계정에서 실행)
-- 한 번만 실행한다 (두 번 실행하면 이미 있는 테이블이라는 오류가 난다)
-- 01_create_tables.sql에도 같은 테이블을 넣어 두었으므로, 테이블을 새로 만든 경우에는 실행하지 않는다
-- =====================================================

-- [다시 만들 때만] 아래 주석을 풀고 먼저 실행한다 (처음에는 실행하지 않는다)
-- drop table t_favorite;
-- drop sequence seq_t_favorite_no;


-- 1. 최애 애니 테이블 생성(t_favorite)
--    한 줄 = 회원 한 명이 고른 애니 하나 (한 회원은 5개까지 고를 수 있고, 개수는 프로그램에서 확인한다)
--    no       : 고른 순서 (번호가 작을수록 먼저 고른 것 → 내 정보에 이 순서대로 보인다)
--    unique   : 같은 회원이 같은 애니를 두 번 고를 수 없다
--    member_id가 t_member를 가리키므로, 회원 탈퇴(F-18) 때 회원보다 먼저 지운다 (MemberWithdrawController)
create table t_favorite(
    no          number(5) primary key
    , member_id varchar2(12) not null references t_member(id)
    , anime_no  number(5) not null references t_anime(no)
    , reg_date  date default sysdate
    , unique(member_id, anime_no)
);

create sequence seq_t_favorite_no nocache;


-- 2. 확인 : 테이블과 시퀀스가 하나씩 나와야 한다
select table_name from user_tables where table_name = 'T_FAVORITE';

select sequence_name from user_sequences where sequence_name = 'SEQ_T_FAVORITE_NO';


-- 3. [최애 애니를 고른 뒤 확인] 회원별로 고른 애니를 고른 순서대로 본다
-- select f.no, f.member_id, a.title, f.reg_date
--   from t_favorite f, t_anime a
--  where f.anime_no = a.no
--  order by f.member_id, f.no;
