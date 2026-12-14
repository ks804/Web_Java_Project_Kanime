-- =====================================================
-- t_anime의 리뷰(review) 컬럼 삭제 (hr 계정에서 한 번만 실행)
-- 상세 화면에 '나의 리뷰'를 보여 주지 않기로 해서 컬럼도 없앤다
--
-- 이미 01, 02를 실행해 둔 DB에서만 실행한다
-- (01_create_tables.sql에서도 review를 뺐으므로, 처음부터 새로 만들 때는 실행하지 않는다)
-- 회원·댓글·좋아요 데이터는 그대로 남는다
-- =====================================================

alter table t_anime drop column review;


-- 확인 1 : 컬럼 목록에 REVIEW가 없어야 한다 (NO, TITLE, GENRE, GRADE, STORY, POSTER)
select column_name from user_tab_columns
 where table_name = 'T_ANIME'
 order by column_id;

-- 확인 2 : 애니는 그대로 190개
select count(*) from t_anime;
