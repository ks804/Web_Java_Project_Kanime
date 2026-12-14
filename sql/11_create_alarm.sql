-- =====================================================
-- F-26 알림 : 알림 테이블 만들기 (hr 계정에서 실행)
-- 한 번만 실행한다 (두 번 실행하면 이미 있는 테이블이라는 오류가 난다)
-- 01_create_tables.sql에도 같은 테이블을 넣어 두었으므로, 테이블을 새로 만든 경우에는 실행하지 않는다
-- =====================================================

-- [다시 만들 때만] 아래 주석을 풀고 먼저 실행한다 (처음에는 실행하지 않는다)
-- drop table t_alarm;
-- drop sequence seq_t_alarm_no;


-- 1. 알림 테이블 생성(t_alarm)
--    한 줄 = 회원 한 명이 받은 알림 하나
--    member_id  : 알림을 받는 회원 아이디
--    alarm_type : 'R' 내 댓글에 달린 답글, 'N' 새 공지
--    comment_no : 답글 알림이면 새 답글 번호 (공지 알림이면 null)
--    notice_no  : 공지 알림이면 새 공지 번호 (답글 알림이면 null)
--    message    : 화면에 보여 줄 알림 문구 (알림이 생길 때 만들어 저장한다)
--    link       : 알림을 누르면 갈 주소 (예: /anime/detail.do?no=3#comment15, /notice/detail.do?no=2)
--    read_yn    : 'N' 읽지 않음(처음), 'Y' 읽음
--    답글·공지가 지워지면 그 알림도 같이 지워진다(on delete cascade)
--      → 댓글 삭제(F-12), 전체 댓글 초기화(F-23), 공지 삭제(F-16) 때 알림을 따로 지우지 않아도 된다
--    member_id가 t_member를 가리키므로, 회원 탈퇴(F-18) 때 회원보다 먼저 지운다 (MemberWithdrawController)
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


-- 2. 확인 : 테이블과 시퀀스가 하나씩 나와야 한다
select table_name from user_tables where table_name = 'T_ALARM';

select sequence_name from user_sequences where sequence_name = 'SEQ_T_ALARM_NO';


-- 3. [알림이 생긴 뒤 확인] 회원별로 받은 알림을 최신순으로 본다
-- select no, member_id, alarm_type, message, link, read_yn, reg_date
--   from t_alarm
--  order by no desc;
