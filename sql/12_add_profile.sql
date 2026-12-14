-- =====================================================
-- F-27 프로필 꾸미기 : 회원 테이블에 프로필 칸 3개 추가 (hr 계정에서 실행)
-- 한 번만 실행한다 (두 번 실행하면 이미 있는 칸이라는 오류가 난다)
-- 01_create_tables.sql에도 같은 칸을 넣어 두었으므로, 테이블을 새로 만든 경우에는 실행하지 않는다
-- =====================================================

-- [다시 만들 때만] 아래 주석을 풀고 먼저 실행한다 (처음에는 실행하지 않는다)
-- alter table t_member drop (profile_photo, banner_photo, banner_color);


-- 1. 프로필 칸 추가
--    profile_photo : 프로필 사진 파일 이름 (upload 폴더에 '아이디_profile_시간.확장자'로 저장, 없으면 null)
--    banner_photo  : 배너 사진 파일 이름 (upload 폴더에 '아이디_banner_시간.확장자'로 저장, 없으면 null)
--    banner_color  : 배너 색 (정해 둔 8개 중 하나 : red, orange, yellow, green, blue, navy, purple, gray)
--                    배너 사진이 있으면 사진이 보이고, 없으면 이 색이 보인다
--                    이미 가입한 회원도 기본값 'red'가 들어간다
alter table t_member add (
    profile_photo  varchar2(100)
    , banner_photo varchar2(100)
    , banner_color varchar2(10) default 'red' not null
);


-- 2. 확인 : 모든 회원의 banner_color가 red, 사진 두 칸은 비어 있어야(null) 한다
select id, nickname, profile_photo, banner_photo, banner_color
  from t_member;
