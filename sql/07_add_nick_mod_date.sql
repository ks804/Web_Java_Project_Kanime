-- =====================================================
-- F-17 닉네임 변경 : t_member에 '마지막으로 닉네임을 바꾼 날짜' 칸 추가 (hr 계정에서 실행)
-- 한 번만 실행한다 (두 번 실행하면 이미 있는 칸이라는 오류가 난다)
-- 01_create_tables.sql에도 같은 칸을 넣어 두었으므로, 테이블을 새로 만든 경우에는 실행하지 않는다
-- =====================================================

-- 1. 칸 추가
--    nick_mod_date : 마지막으로 닉네임을 바꾼 날짜 (한 번도 바꾸지 않은 회원은 null)
--    이 날짜에서 7일이 지나야 다시 바꿀 수 있다
alter table t_member add nick_mod_date date;


-- 2. 확인 : nick_mod_date 칸이 보이고, 값은 모두 비어 있어야 한다
select id, nickname, role, nick_mod_date from t_member;


-- [테스트용] 1주일 제한을 다시 시험하고 싶을 때 (아이디를 바꿔서 주석을 풀고 실행)
-- 바꾼 기록 지우기 (바로 다시 바꿀 수 있다)
-- update t_member set nick_mod_date = null where id = 'user01';
-- 8일 전에 바꾼 것으로 만들기 (7일이 지났으니 다시 바꿀 수 있다)
-- update t_member set nick_mod_date = sysdate - 8 where id = 'user01';
-- commit;
