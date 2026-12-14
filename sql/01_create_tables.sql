-- =====================================================
-- Kanime 테이블 생성 (hr 계정에서 실행)
-- 실행 순서 : 01_create_tables.sql -> 02_insert_anime.sql
-- =====================================================

-- [다시 만들 때만] 아래 주석을 풀고 먼저 실행한다 (처음에는 실행하지 않는다)
-- drop table t_alarm;
-- drop table t_recommend;
-- drop table t_favorite;
-- drop table t_comment_like;
-- drop table t_comment;
-- drop table t_notice;
-- drop table t_anime;
-- drop table t_member;
-- drop sequence seq_t_anime_no;
-- drop sequence seq_t_comment_no;
-- drop sequence seq_t_notice_no;
-- drop sequence seq_t_favorite_no;
-- drop sequence seq_t_recommend_no;
-- drop sequence seq_t_alarm_no;


-- 1. 회원 테이블 생성(t_member)
--    role          : 'U' 일반 회원(가입하면 자동으로 'U'), 'A' 관리자(DB에서 직접 바꾼다)
--    nick_mod_date : 마지막으로 닉네임을 바꾼 날짜 (F-17, 한 번도 안 바꿨으면 null, 7일이 지나야 다시 바꿀 수 있다)
--    profile_photo : 프로필 사진 파일 이름 (F-27, 없으면 null, 12_add_profile.sql과 같다)
--    banner_photo  : 배너 사진 파일 이름 (F-27, 없으면 null)
--    banner_color  : 배너 색 (F-27, red·orange·yellow·green·blue·navy·purple·gray 중 하나, 배너 사진이 없을 때 보인다)
create table t_member(
    id              varchar2(12) primary key
    , password      varchar2(100) not null
    , nickname      varchar2(50) not null unique
    , role          char(1) default 'U' check(role in ('U', 'A'))
    , reg_date      date default sysdate
    , nick_mod_date date
    , profile_photo varchar2(100)
    , banner_photo  varchar2(100)
    , banner_color  varchar2(10) default 'red' not null
);


-- 2. 애니 테이블 생성(t_anime)
--    genre  : 여러 장르를 쉼표로 이어서 저장 ('판타지/SF, 액션, 드라마')
--    grade  : S+ ~ D-, 논외
--    poster : images 폴더에 있는 포스터 파일명
create table t_anime(
    no          number(5) primary key
    , title     varchar2(300) not null
    , genre     varchar2(200)
    , grade     varchar2(10)
    , story     varchar2(1000)
    , poster    varchar2(300)
);

create sequence seq_t_anime_no nocache;


-- 3. 댓글 테이블 생성(t_comment)
--    parent_no : 답글이면 원댓글 번호, 원댓글이면 null
--    원댓글을 지우면 답글도 같이 지워진다(on delete cascade)
create table t_comment(
    no          number(5) primary key
    , anime_no  number(5) not null references t_anime(no)
    , member_id varchar2(12) not null references t_member(id)
    , content   varchar2(2000) not null
    , parent_no number(5) references t_comment(no) on delete cascade
    , reg_date  date default sysdate
);

create sequence seq_t_comment_no nocache;


-- 4. 댓글 좋아요/싫어요 테이블 생성(t_comment_like)
--    like_type : 'L' 좋아요, 'D' 싫어요
--    (comment_no, member_id)가 기본키라서 한 회원은 한 댓글에 하나만 누를 수 있다
--    댓글을 지우면 좋아요/싫어요도 같이 지워진다(on delete cascade)
create table t_comment_like(
    comment_no  number(5) references t_comment(no) on delete cascade
    , member_id varchar2(12) references t_member(id)
    , like_type char(1) not null check(like_type in ('L', 'D'))
    , primary key(comment_no, member_id)
);


-- 5. 공지 테이블 생성(t_notice)
--    writer   : 작성한 관리자 아이디
--    mod_date : 수정하면 날짜를 넣는다 (화면에 '· 수정됨' 표시)
create table t_notice(
    no          number(5) primary key
    , title     varchar2(300) not null
    , content   varchar2(4000) not null
    , writer    varchar2(12) not null references t_member(id)
    , reg_date  date default sysdate
    , mod_date  date
);

create sequence seq_t_notice_no nocache;


-- 6. 최애 애니 테이블 생성(t_favorite) (F-24, 09_create_favorite.sql과 같다)
--    한 줄 = 회원 한 명이 고른 애니 하나 (한 회원은 5개까지, 개수는 프로그램에서 확인한다)
--    no     : 고른 순서 (번호가 작을수록 먼저 고른 것)
--    unique : 같은 회원이 같은 애니를 두 번 고를 수 없다
create table t_favorite(
    no          number(5) primary key
    , member_id varchar2(12) not null references t_member(id)
    , anime_no  number(5) not null references t_anime(no)
    , reg_date  date default sysdate
    , unique(member_id, anime_no)
);

create sequence seq_t_favorite_no nocache;


-- 7. 추천 글 테이블 생성(t_recommend) (F-25, 10_create_recommend.sql과 같다)
--    content  : 내용 1000자 (한글 1000자 = 3000바이트)
--    photo    : 사진 파일 이름 (파일은 서버의 upload 폴더, 사진이 없으면 null)
--    writer   : 작성한 회원 아이디
--    mod_date : 수정하면 날짜를 넣는다 (화면에 '· 수정됨' 표시)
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


-- 8. 알림 테이블 생성(t_alarm) (F-26, 11_create_alarm.sql과 같다)
--    member_id  : 알림을 받는 회원 아이디
--    alarm_type : 'R' 내 댓글에 달린 답글, 'N' 새 공지
--    comment_no : 답글 알림의 새 답글 번호 / notice_no : 공지 알림의 새 공지 번호
--    message    : 알림 문구 / link : 알림을 누르면 갈 주소 / read_yn : 'N' 읽지 않음, 'Y' 읽음
--    답글·공지가 지워지면 그 알림도 같이 지워진다(on delete cascade)
create table t_alarm(
    no           number(7) primary key
    , member_id  varchar2(12) not null references t_member(id)
    , alarm_type char(1) not null check(alarm_type in ('R', 'N'))
    , comment_no number(5) references t_comment(no) on delete cascade
    , notice_no  number(5) references t_notice(no) on delete cascade
    , message    varchar2(1000) not null
    , link       varchar2(200) not null
    , read_yn    char(1) default 'N' check(read_yn in ('Y', 'N'))
    , reg_date   date default sysdate
);

create sequence seq_t_alarm_no nocache;


-- 확인 : 테이블 8개, 시퀀스 6개가 나와야 한다
select table_name from user_tables
 where table_name in ('T_MEMBER', 'T_ANIME', 'T_COMMENT', 'T_COMMENT_LIKE', 'T_NOTICE', 'T_FAVORITE', 'T_RECOMMEND', 'T_ALARM');

select sequence_name from user_sequences
 where sequence_name in ('SEQ_T_ANIME_NO', 'SEQ_T_COMMENT_NO', 'SEQ_T_NOTICE_NO', 'SEQ_T_FAVORITE_NO', 'SEQ_T_RECOMMEND_NO', 'SEQ_T_ALARM_NO');


-- [관리자 지정] 회원가입(F-01)을 만든 뒤, 관리자로 쓸 아이디로 가입하고 아래를 실행한다
-- update t_member set role = 'A' where id = '관리자아이디';
-- commit;
