-- =====================================================
-- Kanime 애니 초기 데이터 190개 (t_anime)
-- 01_create_tables.sql을 먼저 실행한 뒤 실행한다
--
-- 기존 사이트(https://kanime-3b014.web.app/)의 데이터를 옮겼다
--   제목·장르·등급 : #anime-data
--   줄거리(story)  : 기존 사이트 리뷰 글의 <리뷰> 앞부분
--   기존 사이트의 '나의 리뷰'는 넣지 않았다 (상세 화면에 보여 주지 않기로 함)
--   포스터(poster) : 기존 사이트와 같은 파일명 (images 폴더에 넣는다)
--
-- 기존 데이터에서 고친 곳
--   보루토 : 등급 '-------' -> '논외'
--   슈타인즈 게이트, 슈타인즈 게이트 0(제로) : 장르 '스릴러' -> '공포/스릴러'
--   노라가미 : 장르 '판타지' -> '판타지/SF'
--   노-게임 노-라이프 : 장르 '두뇌싸움/추리' -> '추리/미스터리'
--   단다단 : 필터에 없는 장르 '오컬트'를 뺌
-- =====================================================

-- 제목에 & 가 있어도 SQL Developer가 값을 묻지 않게 한다
set define off;

insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '2.5 차원의 유혹', '로맨스, 코미디, 학원', 'A', '만화 연구부의 오타쿠 남학생이 코스프레를 사랑하는 여학생을 만나며 벌어지는 러브 코미디.', '2.5 차원의 유혹.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '4월은 너의 거짓말', '로맨스, 드라마, 음악', 'A-', '트라우마로 피아노를 치지 못하게 된 천재 소년이 자유로운 바이올리니스트 소녀를 만나 상처를 치유하는 이야기.', '4월은 너의 거짓말.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '5등분의 신부', '로맨스, 코미디, 학원', 'A-', '가난한 고등학생 주인공이 낙제 위기의 똑같이 생긴 다섯 쌍둥이 자매의 과외를 맡으며 벌어지는 러브 코미디.', '5등분의 신부.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '86:에이티식스', '판타지/SF, 액션, 드라마', 'S+', '공화국의 무인기 취급을 받으며 차별당하는 유색종족 군인들과 그들을 지휘하는 백계종 지휘관의 사투를 그린 SF 메카닉 작품.', '86에이티식스.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, 'lv2부터 치트였던 전직 용사 후보의 유유자적 이세계 라이프', '판타지/SF, 로맨스, 일상', 'D', '용사 후보로 소환됐으나 능력치 부족으로 실격된 주인공이 레벨 2가 되며 치트급 능력을 각성하는 판타지 애니.', 'lv2부터 치트였던 전직 용사 후보의 유유자적 이세계 라이프.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, 'new game! 뉴게임', '일상, 코미디', 'C+', '게임 회사의 그래픽 디자이너로 신입 입사한 사회초년생 소녀와 개성 넘치는 동료들의 직장 생활을 그린 일상물.', 'new game 뉴게임.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, 're.제로부터 시작하는 이세계 생활', '판타지/SF, 공포/스릴러, 액션, 드라마', 'A', '이세계로 소환된 소년이 죽으면 특정 시점으로 시간을 되돌리는 ''사망귀환'' 능력을 얻으며 펼쳐지는 다크 판타지.', 're.제로부터 시작하는 이세계 생활.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '가끔씩 툭하고 러시아어로 부끄러워하는 옆자리의 아라 양', '로맨스, 코미디, 학원', 'B+', '러시아인 어머니를 둔 완벽한 미소녀 아라 양이 옆자리의 남학생에게 러시아어로 속마음을 속삭이는 러브 코미디.', '가끔씩 툭하고 러시아어로 부끄러워하는 옆자리의 아라 양.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '갑철성의 카바네리', '판타지/SF, 액션, 공포/스릴러', 'B+', '불사의 괴물 ''카바네''의 위협에 맞서 증기기관 장갑 열차를 타고 생존 투쟁을 벌이는 스팀펑크 액션물.', '갑철성의 카바네리.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '강철의 연금술사', '판타지/SF, 액션, 드라마', 'S+', '죽은 어머니를 되살리기 위해 금기인 인체연성을 시도했다가 신체를 잃은 엘릭 형제가 원래의 몸을 되찾고자 전설의 ''현자의 돌''을 찾아 떠나는 여정을 그린 다크 판타지 애니', '강철의 연금술사.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '개구리 중사 케로로', '판타지/SF, 코미디, 일상', '논외', '지구를 침략하러 왔다가 평범한 가정집에 얹혀살게 된 외계 개구리 소대원들의 좌충우돌 지구 정복기.', '개구리 중사 케로로.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '검풍전기 베르세르크', '판타지/SF, 액션', 'S+', '검사 가츠가 가혹한 운명과 저주에 맞서 끊임없이 덮쳐오는 마물들과 사투를 벌이는 처절한 복수극', '검풍전기 베르세르크.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '고블린 슬레이어', '판타지/SF, 액션, 공포/스릴러', 'B+', '오직 고블린만을 전문적으로 사냥하는 냉혹한 모험가의 처절한 사투를 그린 다크 판타지.', '고블린 슬레이어.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '공주님 고문의 시간입니다', '판타지/SF, 일상, 코미디', 'C+', '국왕군 국왕의 딸이자 기사인 공주가 마왕군에 붙잡혀 맛있는 음식과 유혹으로 고문을 당하는 힐링 코미디.', '공주님 고문의 시간입니다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '괴롭히지 말아요, 나가토로 양', '로맨스, 코미디, 일상, 학원', 'B-', '소심한 미술부 선배를 장난기 가득한 후배 나가토로 양이 끊임없이 놀리고 괴롭히는 학원 러브 코미디.', '괴롭히지 말아요, 나가토로 양.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '괴수 8호', '판타지/SF, 액션', 'B+', '괴수 방위대의 꿈을 포기하고 괴수 청소업을 하던 청년이 의문의 생물과 융합해 괴수로 변신하는 능력을 얻는 액션물.', '괴수 8호.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '귀엽기만 한게 아닌 시키모리양', '로맨스, 코미디, 일상, 학원', 'B', '불운 체질의 남학생과 평소에는 귀엽지만 위기 상황에서는 카리스마 넘치는 멋진 여자친구 시키모리 양의 러브 코미디.', '귀엽기만 한게 아닌 시키모리양.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '그 비스크 돌은 사랑을 한다', '로맨스, 일상, 학원', 'A-', '히나 인형의 얼굴을 만드는 장인을 꿈꾸는 소년이 코스프레를 좋아하는 인기 만점 미소녀의 의상 제작을 맡게 되는 로맨스.', '그 비스크 돌은 사랑을 한다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '그날 본 꽃의 이름을 우린 아직 모른다', '드라마, 판타지/SF, 일상', 'B+', '어린 시절 사고로 세상을 떠난 소녀의 유령이 다시 나타나면서 흩어졌던 소꿉친구들이 재회하는 감동 드라마.', '그날 본 꽃의 이름을 우린 아직 모른다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '기생수', '판타지/SF, 액션, 공포/스릴러', 'S', '인간의 뇌를 차지해 신체를 변형시키는 정체불명의 기생생물들이 지구에 침투하는 SF 스릴러.', '기생수.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '나 혼자만 레벨 업', '판타지/SF, 액션', 'A-', '인류 최약체로 불리던 헌터가 던전에서 죽을 위기를 넘긴 후 자신에게만 보이는 퀘스트 창을 통해 무한 성장하는 판타지.', '나 혼자만 레벨 업.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '나루토', '판타지/SF, 액션, 드라마', 'S', '나뭇잎 마을의 문제아 소년이 마을의 우두머리인 ''호카게''를 목표로 성장해 나가는 닌자 액션 대서사시.', '나루토.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '나만이 없는 거리', '추리/미스터리, 공포/스릴러, 판타지/SF, 드라마', 'A-', '어머니의 죽음을 막기 위해 과거로 타임루프한 주인공이 어린 시절 일어났던 연속 유괴 사건의 진상을 쫓는 추리 스릴러.', '나만이 없는 거리.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '나에게 천사가 내려왔다', '일상, 코미디', 'C-', '극도로 낯을 가리는 여대생이 여동생의 초등학생 친구에게 첫눈에 반해 친해지기 위해 고군분투하는 일상 코미디.', '나에게 천사가 내려왔다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '나의 행복한 결혼', '로맨스, 판타지/SF, 드라마', 'B-', '이능력 가문에서 태어났으나 능력이 없어 구박받던 소녀가 냉혹하다고 소문난 군인과 정략결혼을 하게 되는 로맨스 판타지.', '나의 행복한 결혼.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '나의 히어로 아카데미아', '판타지/SF, 액션, 학원', 'S', '초능력이 당연한 세계에서 무개성으로 태어난 소년이 최고의 히어로로부터 힘을 이어받아 성장하는 정통 히어로물.', '나의 히어로 아카데미아.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '나이츠 & 매직', '판타지/SF, 액션', 'D+', '중증 프라모델 오타쿠인 프로그래머가 마법과 거대 로봇이 존재하는 이세계로 환생해 활약하는 메카닉 판타지.', '나이츠 & 매직.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '낙제 기사의 영웅담', '판타지/SF, 액션, 로맨스, 학원', 'C', '마법 재능이 없어 ''낙제 기사''로 불리는 소년이 이국의 천재 황녀를 만나 학교 최강을 목표로 검을 겨루는 학원 판타지.', '낙제 기사의 영웅담.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '남녀의 우정은 성립할까? 아니 그렇지 않아!!', '로맨스, 코미디, 학원', 'C+', '고등학교 시절부터 영원한 우정을 맹세한 절친 남녀가 점차 서로에게 이성의 감정을 느끼기 시작하는 청춘 러브 코미디.', '남녀의 우정은 성립할까 아니 그렇지 않아.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '남자 고교생의 일상', '코미디, 일상, 학원', 'B', '평범한 남자 고등학교에 다니는 소년들의 특별할 것 없지만 지극히 유쾌하고 황당한 일상을 담은 병맛 개그물.', '남자 고교생의 일상.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '내 뇌속의 선택지가 학원 러브 코미디를 전력으로 방해하고 있다', '로맨스, 코미디, 판타지/SF, 학원', 'D', '머릿속에 갑자기 나타난 황당한 선택지를 무조건 실행해야만 하는 저주에 걸린 주인공의 수난기를 그린 개그 러브 코미디.', '내 뇌속의 선택지가 학원 러브 코미디를 전력으로 방해하고 있다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '내 마음의 위험한 녀석', '로맨스, 코미디, 학원', 'A', '중2병에 걸려 같은 반의 인기 미소녀를 관찰하던 음침한 소년이 점차 그녀의 반전 매력에 빠져드는 청춘 로맨스.', '내 마음의 위험한 녀석.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '내 여동생이 이렇게 귀여울리가 없어!', '일상, 로맨스, 코미디', 'C', '평소 사이가 소원했던 여동생이 사실은 중증 미소녀 게임 오타쿠라는 비밀을 알게 된 오빠의 고민 상담 일기.', '내 여동생이 이렇게 귀여울리가 없어.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '내 이야기!!', '로맨스, 코미디, 학원', 'B', '험상궂은 외모와 달리 따뜻한 마음씨를 가진 유도부 남학생이 위험에서 구해준 순진한 미소녀와 사랑에 빠지는 순정 로맨스.', '내 이야기.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '내가 연인이 될 수 있을리 없잖아 무리무리 *무리가 아니었다?!', '로맨스, 코미디, 학원', 'A-', '아웃사이더 생활을 청산하고 고등학교에서 인싸가 되려던 소녀가 학교 최고의 미소녀에게 고백을 받으며 시작되는 백합 러브 코미디.', '내가 연인이 될 수 있을리 없잖아 무리무리 무리가 아니었다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '너를 너무너무너무 좋아하는 100명의 그녀', '로맨스, 코미디, 학원', 'B', '고등학교에서 운명의 상대를 100명이나 만나게 된 주인공이 그녀들을 모두 행복하게 만들기 위해 고군분투하는 하렘 코미디.', '너를 너무너무너무 좋아하는 100명의 그녀.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '너에게 닿기를', '로맨스, 일상, 학원, 드라마', 'A+', '음산한 외모 탓에 오해를 받던 소녀가 학급 최고의 인기남을 만나 친구를 사귀고 사랑을 배우며 성장하는 순정 만화의 정석.', '너에게 닿기를.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '노-게임 노-라이프', '판타지/SF, 코미디, 추리/미스터리', 'B', '모든 것이 게임으로 결정되는 이세계로 소환된 천재 백수 남매가 인류를 이끌고 신의 자리에 도전하는 지략 판타지.', '노-게임 노-라이프.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '노라가미', '판타지/SF, 액션, 드라마', 'B', '사람들에게 잊혀져 가는 무명 신 ''야토''가 자신의 신사와 신도를 얻기 위해 여러 의뢰를 해결해나가는 이야기', '노라가미.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '니세코이', '로맨스, 코미디, 학원', 'A-', '야쿠자 가문을 이을 후계자와 갱단 두목의 딸이 조직 간의 전쟁을 막기 위해 억지로 가짜 연인 행세를 하며 벌어지는 학원 하렘 코미디.', '니세코이.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '닥터스톤', '판타지/SF, 코미디, 액션', 'B+', '전 인류가 돌로 변해버린 수천 년 후의 지구에서 천재 과학 소년이 과학의 힘으로 문명을 재건해 나가는 SF 생존 판타지.', '닥터스톤.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '단다단', '판타지/SF, 액션, 코미디', 'B-', '유령을 믿는 여고생과 UFO를 믿는 오타쿠 소년이 각자의 초자연적 존재를 마주하며 저주와 외계인에 맞서는 오컬트 배틀물.', '단다단.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '당신은 저승님.', '일상, 로맨스, 액션', 'C+', '전직 암살자 출신의 청순한 메이드 소녀가 평범한 남고생의 집에 고용되면서 벌어지는 일상 로맨스 코미디.', '당신은 저승님..jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '덤벨 몇 킬로까지 들 수 있어?', '코미디, 스포츠, 일상', 'B-', '먹는 것을 좋아하는 여고생이 다이어트를 위해 헬스장에 등록하면서 벌어지는 본격 헬스 운동 예능 코미디.', '덤벨 몇 킬로까지 들 수 있어.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '데스노트', '추리/미스터리, 공포/스릴러, 판타지/SF', 'A+', '이름을 적으면 사람이 죽는 사신의 노트를 얻은 천재 고등학생과 그를 쫓는 세계 최고의 명탐정 간의 숨 막히는 두뇌 싸움.', '데스노트.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '도라에몽', '판타지/SF, 일상, 코미디', '논외', '미래에서 온 고양이형 로봇 도라에몽이 불운한 초등학생 진구를 돕기 위해 신비한 비밀 도구를 꺼내며 펼쳐지는 국민 애니메이션.', '도라에몽.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '도메스틱 그녀', '로맨스, 드라마', 'C', '첫사랑인 여선생님과 첫 경험 상대인 소녀가 아버지를 통해 갑자기 한 가족의 자매로 엮이게 되면서 시작되는 파격적인 로맨스 드라마.', '도메스틱 그녀.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '도원암귀', '판타지/SF, 액션, 학원', 'C', '모모타로의 후손인 도깨비 사냥꾼 조직에 맞서 싸우는 진짜 도깨비의 혈통을 이어받은 소년의 복수와 성장을 그린 판타지 액션물.', '도원암귀.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '도쿄 리벤져스', '판타지/SF, 액션, 학원, 드라마', 'B+', '인생의 밑바닥을 치던 청년이 첫사랑의 죽음을 막기 위해 12년 전 양아치 시절로 타임리프해 폭주족 조직의 정점에 도전하는 서스펜스 액션.', '도쿄 리벤져스.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '도쿄구울', '판타지/SF, 액션, 공포/스릴러', 'A-', '인간을 먹는 괴인 ''구울''의 장기를 이식받아 반구울이 되어버린 평범한 대학생의 잔혹하고 비극적인 운명을 그린 다크 판타지.', '도쿄구울.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '러브라이브!', '학원, 드라마, 음악, 일상', 'A+', '폐교 위기에 처한 학교를 구하기 위해 여고생들이 스스로 스쿨 아이돌 그룹을 결성하여 대회를 향해 나아가는 청춘 성장물.', '러브라이브.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '로드 엘멜로이 II세의 사건부', '판타지/SF, 추리/미스터리', 'B', '마술사들의 총본산 시계탑에서 펼쳐지는 마술과 신비가 얽힌 기이한 사건들을 해결하는 탐정 미스터리 판타지.', '로드 엘멜로이 II세의 사건부.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '리코리스 리코일', '액션, 일상, 코미디', 'B-', '일본의 치안을 비밀리에 유지하는 지부의 요원인 두 소녀가 평화를 지키기 위해 카페를 거점으로 활약하는 오리지널 액션 애니메이션.', '리코리스 리코일.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마녀의 여행', '판타지/SF, 일상, 드라마', 'B+', '재능 있는 젊은 마녀 일레이나가 세계 곳곳을 여행하며 다양한 사람들과 만나고 헤어지는 이야기를 담은 옴니버스 판타지.', '마녀의 여행.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마법소녀 마도카 마기카', '판타지/SF, 공포/스릴러, 드라마', 'A-', '평범한 여중생들이 소원을 이루어주는 계약을 맺고 마법소녀가 되면서 마주하는 잔혹한 운명을 그린 다크 판타지.', '마법소녀 마도카 마기카.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마법소녀 사이트', '판타지/SF, 액션, 공포/스릴러', 'A-', '학교와 가정에서 끔찍한 학대를 받던 소녀가 의문의 웹사이트를 통해 마법의 힘을 얻고 잔혹한 불행에 맞서는 다크 판타지.', '마법소녀 사이트.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마법진 구루구루/전설의 마법 쿠루쿠루', '판타지/SF, 코미디, 액션', 'B-', '용사 소년과 실패작 마법을 쓰는 마법사 소녀가 부활한 마왕을 타도하기 위해 떠나는 클래식 RPG풍 개그 판타지.', '마법진 구루구루전설의 마법 쿠루쿠루.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마사무네의 리벤지', '코미디, 로맨스, 학원', 'C', '어린 시절 뚱뚱하다며 자신을 찬 미소녀에게 복수하기 위해 혹독한 다이어트로 훈남이 되어 돌아온 소년의 러브 코미디.', '마사무네의 리벤지.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마술 선배', '일상, 코미디, 학원', 'C', '마술을 무대에서 보여주고 싶어 하지만 극심한 무대공포증 때문에 매번 어설픈 실수와 해프닝을 연발하는 선배를 둔 동아리 코미디.', '마술 선배.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마슐', '판타지/SF, 액션, 코미디, 학원', 'A', '마법이 곧 신분인 세계에서 마법을 전혀 쓰지 못하지만 압도적인 근육과 육체 역량으로 모든 마법을 분쇄하는 소년의 개그 판타지.', '마슐.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마왕2099', '판타지/SF, 액션', 'B-', '먼 과거에 봉인되었다가 고도로 과학 문명이 발달한 사이버펑크 도시 ''신주쿠 2099''에 부활한 마왕의 세계 정복기.', '마왕2099.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '마요치키!', '코미디, 로맨스, 학원', 'C', '여성 공포증이 있는 남고생이 학교 최고의 미소녀 집사가 사실은 남장 여자라는 비밀을 알게 되며 시작되는 학원 러브 코미디.', '마요치키.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '메이드 인 어비스', '판타지/SF, 공포/스릴러, 드라마', 'A-', '끝을 알 수 없는 거대한 수수께끼의 구덩이 ''어비스''의 심층을 향해 떠나는 어린 소녀와 로봇 소년의 모험을 그린 판타지.', '메이드 인 어비스.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '명탐정 코난', '추리/미스터리', '논외', '천재 고등학생 탐정 신이치(남도일)이 검은 조직의 의문의 약을 먹고 꼬마 아이가 되어버린 후, ''코난''이라는 이름으로 정체를 숨긴 채 수많은 사건들을 해결해 나가는 추리 애니', '명탐정 코난.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '무능한 나나', '판타지/SF, 학원, 추리/미스터리, 공포/스릴러', 'B+', '초능력을 가진 청소년들이 모인 격리된 섬의 학교에 평범한 무능력자 소녀가 전학 와 인류의 적을 사냥하는 지략 스릴러.', '무능한 나나.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '무직전생 ~이세계에 갔으면 최선을 다한다~', '판타지/SF, 액션, 로맨스, 드라마', 'A', '현실에서 쓰레기 같은 삶을 살다 죽은 백수 청년이 마법이 존재하는 이세계의 아기로 환생해 과거를 반성하고 열심히 살아가는 대서사시.', '무직전생 ~이세계에 갔으면 최선을 다한다~.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '문호 스트레이독스', '판타지/SF, 액션, 추리/미스터리', 'A', '실존했던 유명 문학 작가들의 이름을 딴 캐릭터들이 각자의 대표작을 모티브로 한 초능력을 바탕으로 벌이는 이능력 배틀물.', '문호 스트레이독스.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '바이올렛 에버가든', '판타지/SF, 드라마, 로맨스', 'S', '전쟁터에서 도구로만 살아온 감정 없는 소녀 군인이 전후 대필 작가인 ''자동 수기 인형''으로 일하며 사랑의 의미를 배워가는 감동 대작.', '바이올렛 에버가든.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '바케모노가타리', '판타지/SF, 추리/미스터리, 로맨스', 'B+', '괴이와 엮여 반흡혈귀 체질이 된 남고생이 기이한 현상으로 고통받는 미소녀들의 괴이를 해결해 주는 미스터리 학원 판타지.', '바케모노가타리.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '방패 용사 성공담', '판타지/SF, 액션, 드라마', 'B', '사성 용사 중 하나인 ''방패 용사''로 이세계에 소환됐으나 동료의 배신으로 모든 명예를 잃고 바닥에서부터 시작하는 밑바닥 생존기.', '방패 용사 성공담.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '뱅드림!', '음악, 일상, 학원', 'B-', '음악을 사랑하는 여고생들이 밴드를 결성하고 함께 악기를 연주하며 무대를 만들어가는 청춘 음악 애니메이션.', '뱅드림.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '베이블레이드 버스트', '액션, 스포츠, 학원', 'B+', '팽이 배틀인 ''베이블레이드''에 열정을 바치는 소년들의 뜨거운 승부와 우정을 그린 스포츠 완구 액션 애니메이션.', '베이블레이드 버스트.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '변변찮은 마술강사의 금기교전', '판타지/SF, 액션, 코미디, 학원', 'C', '평소에는 무기력하고 한심해 보이지만 위기 상황에서는 압도적인 마술 무효화 능력으로 학생들을 구하는 임시 마술강사의 학원 판타지.', '변변찮은 마술강사의 금기교전.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '보루토', '판타지/SF, 액션', '논외', '닌자 세계의 영웅 나루토의 아들 보루토가 평화로워진 시대 이면에 도사린 새로운 위협에 맞서 성장해 나가는 넥스트 제너레이션 액션.', '보루토.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '보이는 여고생', '공포/스릴러, 코미디, 일상', 'B', '어느 날 갑자기 평범한 여고생의 눈에 기괴하고 끔찍한 귀신들이 보이기 시작하면서 벌어지는 호러 코미디.', '보이는 여고생.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '봇치 더 록!', '코미디, 일상, 음악', 'B', '극심한 대인기포증을 가진 외톨이 기타리스트 소녀가 우연히 결속 밴드에 가입해 동료들과 함께 성장해 나가는 청춘 음악 코미디.', '봇치 더 록.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '불꽃소방대', '판타지/SF, 액션', 'A', '원인 불명의 인체 발화 현상으로 괴물이 되는 ''화염인간''에 맞서 싸우는 특수 소방대원들의 활약을 그린 SF 판타지 액션.', '불꽃소방대.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '블랙 클로버', '판타지/SF, 액션, 코미디', 'A-', '마법이 전부인 세계에서 마력이 전혀 없이 태어난 소년이 마법 제국의 정점인 ''마법제''를 목표로 거침없이 나아가는 소년 만화.', '블랙 클로버.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '블렌드s', '일상, 코미디, 로맨스', 'B', '화가 나면 무서워지는 눈매 탓에 알바 면접에 떨어지던 소녀가 속성별 캐릭터를 연기하는 독특한 카페의 ''새디스트'' 담당으로 고용되는 일상 코미디.', '블렌드s.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '블루 록', '스포츠, 액션', 'B+', '일본의 월드컵 우승을 위해 전국에서 모인 300명의 유망주 공격수들을 고립된 시설에 가두고 경쟁시키는 파격적인 축구 서바이벌 액션.', '블루 록.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '비스타즈', '드라마, 로맨스, 공포/스릴러', 'B+', '의인화된 육식동물하고 초식동물이 공존하는 기숙형 학교에서 벌어지는 연쇄 살해 사건과 종족 간의 갈등을 그린 드라마.', '비스타즈.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '비질랜티', '판타지/SF, 액션', 'A-', '코이치는 히어로를 동경하면서도 꿈을 포기한 대학생이지만 어느 날 운명처럼 범죄자인지 자경단인지 모를 복면남을 만나고 일어나는 『나의히어로아카데미아』스핀오프 비합법 히어로 스토리', '비질랜티.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '빙과', '추리/미스터리, 일상, 학원', 'B-', '에너지 절약형 천재 소년이 호기심 왕성한 명문가 소녀를 만나 고전부에서 소소한 일상의 수수께끼들을 풀어가는 학원 미스터리.', '빙과.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사랑과 거짓말', '로맨스, 드라마, 판타지/SF', 'B-', '정부가 유전자 정보를 분석해 최적의 결혼 상대를 강제로 지정해 주는 디스토피아적 미래를 배경으로 한 청춘 로맨스.', '사랑과 거짓말.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사랑은 비가 갠 뒤처럼', '일상, 로맨스, 드라마', 'B+', '아킬레스건 부상으로 육상을 그만두고 상실감에 빠진 17세 여고생이 아르바이트 카페의 45세 이혼남 점장에게 순수한 사랑을 느끼는 로맨스 드라마.', '사랑은 비가 갠 뒤처럼.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사랑은 세계정복 후에', '코미디, 로맨스, 판타지/SF', 'C+', '정의의 영웅 전대의 레드 리더와 악의 비밀 조직의 미소녀 전투 대장이 세상의 눈을 피해 몰래 비밀 연애를 하는 러브 코미디.', '사랑은 세계정복 후에.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사망 유희로 밥을 먹는다.', '판타지/SF, 공포/스릴러, 액션', 'C+', '거액의 상금이 걸린 목숨을 담보로 한 잔혹한 서바이벌 게임에 참여해 생존을 이어가는 소녀들의 스릴러 판타지.', '사망 유희로 밥을 먹는다..jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사슴아이 어슬렁어슬렁 호시탐탐', '코미디, 일상, 학원', 'C', '과거를 숨지고 모범생으로 살아가는 전직 날라리 여고생 앞에 사슴 뿔을 가진 정체불명의 인간 사슴 소녀가 나타나며 시작되는 초현실주의 병맛 일상 코미디.', '사슴아이 어슬렁어슬렁 호시탐탐.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사이버펑크: 엣지러너', '판타지/SF, 액션, 드라마', 'S', '기술과 신체 개조가 지배하는 디스토피아 도시 나이트 시티에서 모든 것을 잃은 소년이 생존을 위해 부법 용병 ''엣지러너''가 되어 질주하는 SF 액션.', '사이버펑크 엣지러너.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사이키 쿠스오의 재난', '판타지/SF, 코미디, 일상, 학원', 'B+', '순간이동, 독심술, 염력 등 세상을 파멸시킬 수준의 초능력을 가졌으나 그저 평범하고 조용한 일상을 원하는 고등학생의 개그 일상물.', '사이키 쿠스오의 재난.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '사카모토 입니다만?', '코미디, 일상, 학원', 'B', '일거수일투족이 모두 쿨하고 스타일리시하며 완벽한 고등학생 사카모토의 기상천외한 일상을 담은 병맛 코미디.', '사카모토 입니다만.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '살육의 천사', '공포/스릴러, 추리/미스터리', 'B-', '빌딩 지하 최하층에서 눈을 뜬 기억상실증 소녀와 낫을 든 연쇄살인마 소년이 기괴한 살육의 빌딩을 탈출하기 위해 맺은 기묘한 약속과 연대를 그린 서스펜스 스릴러.', '살육의 천사.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '샤를로트', '판타지/SF, 드라마, 학원', 'C', '사춘기 청소년 중 아주 일부에게만 발현되는 불완전 초능력을 가진 소년이 특수 능력을 가진 이들을 보호하는 학생회에 스카웃되며 벌어지는 SF 드라마.', '샤를로트.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '성검 학원의 마검사', '판타지/SF, 액션, 학원', 'D-', '천년 전의 대마왕이 봉인에서 깨어났으나 10살 어린아이의 모습으로 부활해 인류를 위협하는 괴수 ''공백''에 맞서 싸우는 학원 판타지 액션.', '성검 학원의 마검사.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '세계 최고의 암살자 이세계 귀족으로 전생하다', '판타지/SF, 액션', 'D-', '조직에 배신당해 죽은 현대의 전설적인 암살자가 이세계의 암살 가문 귀족으로 환생해 예언된 용사를 암살하라는 미션을 수행하는 판타지 지략물.', '세계 최고의 암살자 이세계 귀족으로 전생하다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '소드 아트 온라인', '판타지/SF, 액션, 로맨스', 'A', '가상현실 게임 속에 갇혀 게임 속의 죽음이 현실의 죽음이 되는 잔혹한 서바이벌에 처한 플레이어들의 사투를 그린 SF 판타지.', '소드 아트 온라인.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '손끝과 연연', '드라마, 로맨스', 'A-', '청각 장애가 있는 유키와 같은 대학교 선배 이츠오미의 퓨어 러브 스토리', '손끝과 연연.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '수염을 깎다. 그리고 여고생을 줍다.', '드라마, 로맨스, 일상', 'C-', '실연의 아픔으로 술에 취해 귀가하던 직장인이 길거리에 주저앉아 가출 생활을 하던 여고생을 만나 한 지붕 아래 공존하게 되는 치유계 드라마.', '수염을 깎다. 그리고 여고생을 줍다..jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '슈타인즈 게이트', '판타지/SF, 추리/미스터리, 공포/스릴러', 'S+', '우연히 과거로 문자 메시지를 보낼 수 있는 타임머신을 개발하면서 세계선의 거대한 음모에 휘말리는 SF 루프물의 정석.', '슈타인즈 게이트.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '슈타인즈 게이트 0(제로)', '판타지/SF, 추리/미스터리, 공포/스릴러', 'S+', '주인공이 첫사랑을 구하는 데 실패하고 절망에 빠진 채 살아가는 또 다른 세계선의 이야기를 다룬 슈타인즈 게이트의 정통 속편.', '슈타인즈 게이트 0.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '스킵과 로퍼', '로맨스, 일상, 코미디, 학원', 'C', '시골에서 도쿄의 명문 고등학교로 진학한 순수하고 야무진 소녀가 완벽해 보이지만 마음의 짐을 가진 도시 소년을 만나며 펼쳐지는 무공해 힐링 청춘물.', '스킵과 로퍼.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '스파이x패밀리', '코미디, 액션, 일상', 'A', '엘리트 스파이 남편, 암살자 아내, 마음을 읽는 초능력자 딸이 각자의 정체를 숨긴 채 위장 가족을 구성해 살아가는 액션 코미디.', '스파이x패밀리.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '시원찮은 그녀를 위한 육성방법', '로맨스, 코미디, 학원', 'A+', '오타쿠 고등학생이 평범하고 존재감 없는 반 미소녀를 메인 히로인으로 삼아 동인 미소녀 게임을 제작하는 학원 러브 코미디.', '시원찮은 그녀를 위한 육성방법.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '신중용사-이 용사가 zzang 짱 쎈 주제에 너무 신중하다', '판타지/SF, 액션, 코미디', 'B-', '능력치는 최강이지만 슬라임 한 마리를 상대로도 필살기를 남발할 정도로 극도로 신중한 용사와 그에게 휘둘리는 초짜 여신의 이세계 구원 코미디 판타지.', '신중용사-이 용사가 zzang 짱 쎈 주제에 너무 신중하다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '심심한 칠드런', '로맨스, 코미디, 학원', 'C+', '같은 학교에 다니는 여러 쌍의 고등학생 커플들의 각양각색 연애 사정과 풋풋한 고백 과정을 담은 옴니버스 형식의 학원 로맨스 코미디.', '심심한 칠드런.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '쓰레기의 본망', '로맨스, 드라마, 학원', 'C+', '각자 이뤄질 수 없는 짝사랑의 상대가 있는 두 고등학생이 서로를 짝사랑 상대의 대용품으로 삼아 사귀기 시작하는 일탈적이고 위태로운 청춘 드라마.', '쓰레기의 본망.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '아카메가 벤다', '판타지/SF, 액션, 공포/스릴러', 'B+', '부패한 제국을 처단하고 새로운 세상을 만들기 위해 어둠 속에서 암살 활동을 벌이는 비밀 조직 ''나이트레이드''의 처절한 사투를 그린 다크 판타지 액션.', '아카메가 벤다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '아픈건 싫으니까 방어력에 올인하려고 합니다', '판타지/SF, 액션, 일상, 코미디', 'C+', '게임을 처음 시작한 초보 소녀가 아픈 것이 싫다는 이유로 모든 스탯을 방어력에 투자했다가 무적의 치트 캐릭터가 되는 게임 판타지.', '아픈건 싫으니까 방어력에 올인하려고 합니다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '악역 영애 Lv.99 ~히든 보스는 맞지만 마왕은 아니에요~', '판타지/SF, 코미디, 학원', 'C', 'RPG 게임 속 악역 영애이자 히든 보스로 환생한 여대생이 생존을 위해 레벨업에 몰두했다가 레벨 99 최강자가 되어 벌어지는 판타지 코미디.', '악역 영애 Lv.99 ~히든 보스는 맞지만 마왕은 아니에요~.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '알바뛰는 마왕님!!', '판타지/SF, 코미디, 일상', 'C+', '용사에게 패해 현대 일본 도쿄로 도망쳐온 마왕이 마력을 잃고 생계를 위해 패스트푸드점에서 성실하게 알바를 하며 살아가는 일상 반전 코미디.', '알바뛰는 마왕님.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '암살교실', '판타지/SF, 액션, 코미디, 학원', 'B+', '지구를 파괴하겠다는 괴생명체가 중학교 낙제반의 담임선생님으로 부임하고, 학생들이 졸업 전까지 그를 암살하라는 미션을 받으며 벌어지는 학원 액션 드라마.', '암살교실.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '야마다 군과 Lv999의 사랑을 하다', '로맨스, 코미디, 일상', 'B+', '남자친구에게 차이고 상심한 여대생이 온라인 게임에서 만난 무뚝뚝한 천재 고등학생 게이머와 현실에서 엮이며 시작되는 로맨스 코미디.', '야마다 군과 Lv999의 사랑을 하다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '약사의 혼잣말', '추리/미스터리, 드라마, 로맨스', 'A', '유곽에서 약사로 일하다 황궁의 하녀로 납치된 소녀가 뛰어난 약학 지식과 추리력으로 황궁 내의 기이한 독살 사건과 음모들을 해결하는 미스터리 시대극.', '약사의 혼잣말.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '약속의 네버랜드', '공포/스릴러, 추리/미스터리, 판타지/SF', 'B+', '고아원에서 행복하게 자라던 아이들이 사실은 자신들이 괴물의 식량으로 키워지고 있다는 잔혹한 진실을 알게 된 후 탈출을 감행하는 서스펜스 스릴러.', '약속의 네버랜드.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '어둠의 실력자가 되고 싶어서!', '판타지/SF, 액션, 코미디', 'B', '배후에서 사건을 조종하는 ''어둠의 실력자''를 동경하던 소년이 이세계로 환생해 자신의 중2병 망상을 실현하는 착각물 판타지.', '어둠의 실력자가 되고 싶어서.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '어떤 과학의 초전자포', '판타지/SF, 액션, 학원', 'A-', '초능력자들을 육성하는 거대 학원도시에서 전기를 자유자재로 다루는 미소녀 ''레일건''과 그녀의 친구들이 도시의 이면에 숨겨진 음모와 사건들을 해결하는 학원 액션 판타지.', '어떤 과학의 초전자포.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '어서오세요 실력 지상주의 교실에', '학원, 추리/미스터리, 드라마', 'C+', '철저한 실력 능력주의로 모든 대우가 결정되는 명문 고등학교에서, 최하위 반에 배정된 천재 소년이 배후에서 반을 승리로 이끄는 학원 지략 서스펜스.', '어서오세요 실력 지상주의 교실에.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '어쨌든 귀여워!', '로맨스, 코미디, 일상', 'B+', '수수께끼의 미소녀 츠카사에게 운명적으로 첫눈에 반한 소년 유자키 나사, 둘 만의 결혼 생활을 다룬 러브 코미디', '어쨌든 귀여워.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '언데드 언럭', '판타지/SF, 액션, 코미디', 'B-', '닿는 사람에게 불운을 가져다주는 자살 희망 소녀와 절대 죽지 않는 불사의 능력을 가진 남자가 만나 세계의 법칙에 맞서 싸우는 이능력 배틀물.', '언데드 언럭.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '에로망가선생', '로맨스, 코미디, 일상', 'B', '고등학생 라이트노벨 작가인 오빠와 방구석 외톨이이자 정체불명의 에로 일러스트레이터인 여동생이 한 집에서 살며 창작 활동을 하는 학원 러브 코미디.', '에로망가선생.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '에미야 가의 오늘의 밥상', '판타지/SF, 일상', 'B-', '페이트 시리즈의 평행세계를 배경으로, 피튀기는 전쟁 대신 주인공 에미야 시로가 맛있는 요리를 만들어 서번트들과 이웃들에게 대접하는 평화로운 요리 힐링물.', '에미야 가의 오늘의 밥상.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '신세기 에반게리온', '판타지/SF, 액션, 드라마', 'B+', '정체불명의 괴수 ''사도''의 습격에 맞서 생체 병기 에반게리온의 파일럿이 된 소년들의 가혹한 운명과 내면의 고독을 그린 SF 메카닉의 전설적 명작.', '신세기 에반게리온.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '역시 내 청춘 러브 코미디는 잘못됐다.', '로맨스, 코미디, 학원, 드라마', 'A+', '아웃사이더 성향의 남고생이 강제로 ''봉사부''에 입부하여 학교 최고의 미소녀들과 함께 학생들의 고민을 해결해 주는 학원 로맨스 드라마.', '역시 내 청춘 러브 코미디는 잘못됐다..jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '옆자리 괴물군', '로맨스, 코미디, 학원', 'A', '공부밖에 모르는 여고생 시즈쿠와 옆자리 문제아 하루가 우연히 엮이면서 벌어지는 청춘 로맨스', '옆자리 괴물군.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '옆집 천사님 때문에 어느샌가 인간적으로 타락한 사연', '로맨스, 일상, 학원', 'B+', '자취하는 소심한 남고생이 옆집에 사는 학교 최고의 완벽한 미소녀 천사님에게 우연히 우산을 빌려준 것을 계기로 교류하기 시작하는 달콤한 러브 코미디.', '옆집 천사님 때문에 어느샌가 인간적으로 타락한 사연.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '요괴워치', '판타지/SF, 코미디, 일상', 'B', '평범한 초등학생 소년이 기묘한 시계 ''요괴워치''를 얻게 되면서 일상 속에 숨어 소동을 일으키는 아기자기한 요괴들과 친구가 되는 아동용 판타지 코미디.', '요괴워치.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '요자쿠라 일가의 대작전', '액션, 코미디, 로맨스', 'C+', '극도로 소심한 남고생이 소꿉친구인 스파이 명문 가문의 당주 소녀를 지키기 위해 그녀의 가족들과 혼인하여 스파이 기술을 연마하는 액션 코미디.', '요자쿠라 일가의 대작전.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '우라미치 선생님!', '코미디, 일상', 'C+', '어린이 교육 프로그램에서 체조를 가르치는 호감형 선생님이 방송 중 불쑥불쑥 어두운 현실과 직장인의 팍팍한 속마음을 드러내는 블랙 코미디.', '우라미치 선생님.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '우자키양은 놀고 싶어!', '로맨스, 코미디, 일상', 'C-', '혼자서 조용히 대학 생활을 즐기려는 아싸 선배를 장난기 가득한 후배 우자키 양이 쉴 새 없이 쫓아다니며 괴롭히는 일상 러브 코미디.', '우자키양은 놀고 싶어.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '원펀맨', '판타지/SF, 액션, 코미디', 'A', '어떤 적이든 단 한 번의 펀치로 끝내버리는 압도적인 힘을 가졌으나, 너무 강해서 오히려 지루함을 느끼는 취미 히어로 사이타마의 액션 개그물.', '원펀맨.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '원피스', '판타지/SF, 액션', 'S', '대해적 시대, 전설의 보물 ''원피스''를 찾아 해적왕이 되려는 소년 루피와 개성 넘치는 ''밀짚모자 일당'' 동료들의 모험을 그린 소년 만화의 전설.', '원피스.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '위치워치(witchwatch)', '판타지/SF, 코미디, 로맨스, 학원', 'B', '마녀 수행 중인 덜렁이 소녀와 그녀의 사역마이자 소꿉친구인 오니 혈통의 소년이 한 집에서 동거하며 벌어지는 마법 학원 코미디.', '위치워치.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '윈드 브레이커', '액션, 학원', 'B', '싸움밖에 모르는 고독한 소년이 불량배들의 소굴로 유명 고등학교에 입학했으나, 사실은 마을을 지키는 영웅 집단인 그들과 동화되어 가는 학원 액션물.', '윈드 브레이커.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '유사하렘', '로맨스, 코미디, 학원', 'B-', '연극부 소속의 여고생이 짝사랑하는 선배를 기쁘게 해주기 위해 츤데레, 소악마 등 다양한 캐릭터 인격을 연기하며 달콤한 일상을 보내는 풋풋한 로맨스 코미디.', '유사하렘.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '유희왕', '판타지/SF, 액션', 'B+', '내성적인 소년이 고대 이집트의 유물이자 수수께끼인 ''천년 퍼즐''을 풀며 영혼이 깃든 또 다른 자신과 함께 카드 게임으로 세상의 운명을 건 결투를 벌이는 배틀물.', '유희왕.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '은혼', '코미디, 판타지/SF, 액션', 'A+', '외계인이 지배하는 가상의 에도 시대를 배경으로, 해결사 긴토키와 동료들이 생계를 위해 온갖 기상천외한 의뢰를 해결하는 본격 잡탕 패러디 개그물.', '은혼.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '이 멋진 세계에 축복을!', '판타지/SF, 코미디', 'A', '허무하게 죽어 이세계로 가게 된 남고생이 잉여 여신, 폭렬마법 오타쿠 마법사, 노출증 기사 등 나사 빠진 동료들과 파티를 맺어 살아가는 본격 개그 판타지.', '이 멋진 세계에 축복을.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '이 멋진 세계에 폭염을!', '판타지/SF, 코미디', 'B+', '''이 멋진 세계에 축복을!''의 인기 캐릭터 메구밍이 본편의 주인공을 만나기 전, 마법 학교에서 최상급 마법인 ''폭렬마법''만을 고집하며 성장하는 과정을 그린 스핀오프 애니메이션.', '이 멋진 세계에 폭염을.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '이누야시키', '판타지/SF, 액션, 공포/스릴러', 'A-', '평범하고 무능력한 노인과 사이코패 고등학생이 외계인의 사고로 인해 가공할 무기를 탑재한 기계 인간으로 개조되면서 벌어지는 SF 스릴러.', '이누야시키.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '일하는 세포', '코미디, 일상, 액션', 'B-', '인간의 몸속에 존재하는 약 37조 개의 세포들을 의인화하여, 몸을 지키기 위해 세균과 싸우고 산소를 운반하는 치열한 일상을 그린 유익한 지식 판타지.', '일하는 세포.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '임금님 랭킹', '판타지/SF, 드라마, 액션', 'B+', '귀가 들리지 않고 검도 제대로 쥐지 못할 정도로 약한 거인족의 제1왕자가 신비한 그림자 생물 친구를 만나 진정한 왕으로 성장해 나가는 감동 동화 판타지.', '임금님 랭킹.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '장난을 잘치는 타카기양', '로맨스, 코미디, 일상, 학원', 'A-', '옆자리에 앉은 요물 같은 미소녀 타카기 양이 순진한 남학생 니시카타에게 끊임없이 기발한 장난을 걸고 놀리는 풋풋한 학원 러브 코미디.', '장난을 잘치는 타카기양.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '장송의 프리렌', '판타지/SF, 드라마, 일상', 'A', '마왕을 타도한 용사 일행의 마법사 엘프가 인간 동료들의 죽음을 겪은 후, 인간의 짧은 수명과 마음을 이해하기 위해 새로운 여행을 떠나는 후일담 판타지.', '장송의 프리렌.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '저 능력은 평균치로 해달라고 말했잖아요!', '판타지/SF, 코미디, 일상', 'D', '현생에서 너무 뛰어난 능력 탓에 외로웠던 천재 소녀가 이세계 환생 시 능력을 평균치로 해달라고 소원했으나, 세계 최강과 최약의 중간인 역대급 치트 능력자로 태어나는 코미디 판타지.', '저 능력은 평균치로 해달라고 말했잖아요.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '정반대의 너와 나', '로맨스, 코미디, 학원', 'B+', '주변의 눈치를 보며 분위기를 맞추는 발랄한 인싸 소녀와 자신의 신념이 뚜렷하고 차분한 아싸 소년이 서로의 매력에 이끌려 사귀기 시작하는 무공해 학원 로맨스.', '정반대의 너와 나.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '좀100', '공포/스릴러, 코미디, 액션', 'C', '블랙 기업에서 영혼 없이 착취당하던 청년이 어느 날 도쿄에 좀비 아포칼립스가 발생하자 회사에 안 가도 된다며 기뻐하며 버킷 리스트를 채워가는 코미디 액션.', '좀100.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '종말의 세라프', '판타지/SF, 액션, 드라마', 'B+', '미지의 바이러스로 어른들이 전멸하고 흡혈귀들에게 사육당하던 아이들이 지상으로 탈출해 흡혈귀 섬멸 부대에 입대해 싸우는 다크 판타지 배틀물.', '종말의 세라프.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '죠죠의 기묘한 모험', '판타지/SF, 액션', 'A', '죠스타 가문과 영원의 숙적 디오 브랜드 및 그 후신 세력 간의 대를 이은 거대한 투쟁을 그린 정통 능력자 액션 대서사시.', '죠죠의 기묘한 모험.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '주술회전', '판타지/SF, 액션, 공포/스릴러', 'B+', '인간의 부정적인 감정에서 태어나는 ''주물''과 이를 주술로 제어하고 퇴치하는 ''주술사''들의 처절한 사투를 그린 다크 판타지 배틀 액션.', '주술회전.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '중2병이라도 사랑하고 싶어!', '로맨스, 코미디, 일상, 학원', 'B-', '과거의 중2병 흑역사를 숨기고 평범 고교 생활을 시작하려는 소년 앞에, 현역 중2병에 걸린 미소녀가 나타나며 시작되는 학원 러브 코미디.', '중2병이라도 사랑하고 싶어.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '즉사 치트가 너무 최강이라, 이세계 녀석들이 전혀 상대가 되지 않습니다만.', '판타지/SF, 액션, 코미디', 'D', '이세계로 소환된 학급에서, 생각하는 것만으로 상대를 즉사시킬 수 있는 절대적인 치트 능력을 숨긴 소년이 반 친구들과 마왕군을 무참히 짓밟는 먼치킨 판타지.', '즉사 치트가 너무 최강이라, 이세계 녀석들이 전혀 상대가 되지 않습니다만..jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '지박 소년 하나코 군', '판타지/SF, 로맨스, 코미디, 학원', 'B-', '학원의 7대 불가사의 중 하나인 화장실의 ''하나코 씨''를 소환한 소녀가 사실은 남자아이였던 요괴 하나코 군과 조수를 맺어 교내의 기괴한 사건들을 수습하는 오컬트 로맨스 판타지.', '지박 소년 하나코 군.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '진격의 거인', '판타지/SF, 액션, 공포/스릴러, 드라마', 'S', '식인 거인들의 위협에 맞서 거대한 벽 속에서 고립되어 살아가던 인류가 벽이 무너지면서 마주하는 잔혹한 진실과 생존 투쟁을 그린 다크 판타지 대작.', '진격의 거인.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '짱구는 못 말려', '코미디, 일상', '논외', '5살 떡잎마을의 천방지축 말썽꾸러기 신짱구와 개성 만점 가족, 떡잎마을 방범대 친구들이 펼치는 영원한 국민 일상 애니메이션.', '짱구는 못 말려.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '천원돌파 그렌라간', '판타지/SF, 액션', 'C+', '지하 마을에 갇혀 살던 소년이 작은 드릴을 발견하고 지상으로 나와 거대 로봇을 타고 우주와 인과율을 뚫어내는 정통 열혈 메카닉 애니메이션.', '천원돌파 그렌라간.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '철야의 노래', '판타지/SF, 로맨스, 일상', 'B+', '불면증으로 밤거리를 배회하던 남중생이 아름다운 흡혈귀 소녀를 만나 밤의 즐거움에 눈을 뜨고, 그녀에게 반해 흡혈귀가 되기로 결심하는 청춘 야간 로맨스.', '철야의 노래.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '청의 엑소시스트', '판타지/SF, 액션, 학원', 'D', '마왕 사탄의 사생아로 태어난 소년이 자신을 키워준 양부의 복수를 위해 인간의 편에 서서 마신을 타도하는 퇴마사 ''엑소시스트''가 되어 성장하는 학원 판타지.', '청의 엑소시스트.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '청춘 돼지는 바니걸 선배의 꿈을 꾸지 않는다', '판타지/SF, 로맨스, 학원, 드라마', 'S-', '사춘기 청소년들의 심리적 불안이 기이한 초자연적 현상으로 나타나는 ''사춘기 증후군''을 해결해 나가는 학원 로맨스 미스터리.', '청춘 돼지는 바니걸 선배의 꿈을 꾸지 않는다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '체인소 맨', '판타지/SF, 액션, 공포/스릴러', 'B+', '빚더미에 시달리다 잔혹하게 살해당한 소년이 악마 파트너 포치타와 융합해 체인소의 악마로 부활하여 공안 데빌 헌터로 활약하는 다크 잔혹 액션.', '체인소 맨.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '최애의 아이', '드라마, 추리/미스터리, 판타지/SF, 음악', 'B', '산부인과 의사가 자신이 덕질하던 전설적인 아이돌의 쌍둥이 아들로 환생한 후, 어머니의 충격적인 죽음의 배후를 밝히기 위해 연예계에 투신하는 서스펜스 드라마.', '최애의 아이.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '카구야님은 고백 받고 싶어', '로맨스, 코미디, 학원', 'A-', '명문고 학생회장과 부회장인 두 천재 엘리트가 서로를 짝사랑하면서도, 먼저 고백하면 지는 것이라는 자존심 때문에 상대의 고백을 받아내려 벌이는 두뇌 연애 코미디.', '카구야님은 고백 받고 싶어.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '카케구루이', '학원', 'A-', '도박 실력으로 모든 계급이 정해지는 명문 사립 햣카오 학원에, 도박 그 자체에 쾌락을 느끼는 광기의 전학생 쟈바미 유메코가 나타나면서 학원의 서열을 뒤흔드는 짜릿한 두뇌 싸움을 그린 작품', '카케구루이.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '케이온', '음악, 일상, 코미디, 학원', 'B+', '폐부 위기의 경음악부에 들어온 초보 여고생이 개성 넘치는 동료들과 함께 방과 후 티타임을 즐기며 밴드 활동을 해나가는 일상 학원물.', '케이온.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '코미 양은 커뮤증입니다.', '코미디, 일상, 로맨스, 학원', 'B', '압도적인 미모를 가졌으나 극심한 소통 장애로 말을 하지 못하는 소녀가 평범한 남학생을 만나 고등학교 생활 동안 친구 100명을 만들겠다는 목표를 향해 나아가는 학원 코미디.', '코미 양은 커뮤증입니다..jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '코바야시네 메이드래곤', '판타지/SF, 코미디, 일상', 'B-', '평범한 여직원 코바야시의 집에 이세계의 강력한 드래곤이 찾아와 인간 소녀의 모습을 하고 메이드로 일하며 벌어지는 이종족 공존 일상 코미디.', '코바야시네 메이드래곤.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '쿠로이와 메다카에게 내 귀여움이 통하지 않아', '로맨스, 코미디, 학원', 'C+', '학교 모든 남학생을 흘리는 미소녀가 오직 자신에게만 시선을 주지 않는 금욕주의 규율의 남학생을 반하게 만들기 위해 온갖 수단을 동원하는 러브 코미디.', '쿠로이와 메다카에게 내 귀여움이 통하지 않아.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '쿠보 양은 나를 내버려 두지 않아', '로맨스, 일상, 코미디, 학원', 'B-', '존재감이 너무 없어 타인은 물론 자동문조차 인식하지 못하는 모브 캐릭터 소년에게 오직 학교 최고의 미소녀 쿠보 양만이 그를 찾아내 장난을 걸며 다가오는 무공해 힐링 로맨스.', '쿠보 양은 나를 내버려 두지 않아.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '타마코 마켓', '일상, 코미디', 'B', '떡집 가문의 밝고 순진한 여고생 타마코가 있는 상가에 사람 말을 하는 건방진 새가 나타나면서 벌어지는 아기자기한 시장 일상물.', '타마코 마켓.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '탐정은 이미 죽었다.', '추리/미스터리, 판타지/SF, 로맨스', 'B-', '세계적인 천재 탐정의 조수로 활약하던 소년이 탐정의 비극적인 죽음 이후, 그녀가 남긴 유지를 이어받아 이면에 숨겨진 거대한 음모와 사건들을 해결해 나가는 라이트노벨 기반 미스터리 액션 판타지.', '탐정은 이미 죽었다..jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '터무니 없는 스킬로 이세계 방랑 밥', '판타지/SF, 코미디, 일상', 'B', '이세계로 착오 소환되었으나 현대의 인터넷 쇼핑몰을 이용해 식자재를 공수하는 스킬을 얻은 남자가 전설의 마수들을 요리로 길들이며 여행하는 미식 판타지.', '터무니 없는 스킬로 이세계 방랑 밥.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '토리코', '판타지/SF, 액션', 'A', '세상의 모든 진귀한 식자재를 찾아 나서는 ''미식가''들이 지배하는 세계에서, 전설의 미식가 토리코와 요리사 코마츠가 최고의 풀코스 메뉴를 완성하기 위해 모험하는 열혈 액션물.', '토리코.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '패배 히로인이 너무 많아!', '로맨스, 코미디, 학원', 'A+', '러브 코미디 소설 속에서 주인공과 이어지지 못하고 차여버린 비운의 ''패배 히로인'' 소녀들과 우연히 엮이게 된 아싸 소년의 독특한 청춘 학원 일상물.', '패배 히로인이 너무 많아.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '페어리 테일', '판타지/SF, 액션, 코미디', 'A', '불을 다루는 드래곤 슬레이어 나츠와 성령 마법사 루시가 소속된 최강의 마법사 길드 ''페어리 테일''의 모험과 뜨거운 전투를 그린 정통 판타지.', '페어리 테일.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '페이트 스테이 나이트', '판타지/SF, 액션', 'B', '어떤 소원이든 들어주는 성배를 차지하기 위해 7명의 마술사와 그들이 소환한 전설의 영웅 서번트들이 벌이는 잔혹한 서바이벌 ''성배전쟁''을 그린 판타지 명작.', '페이트 스테이 나이트.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '페이트 스테이 나이트 헤븐즈 필', '판타지/SF, 액션, 공포/스릴러', 'S+', '페이트 스테이 나이트의 가장 어둡고 심오한 세 번째 루트인 극장판 시리즈.', '페이트 스테이 나이트 헤븐즈 필.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '페이트 스테이 나이트 ubw', '판타지/SF, 액션', 'S', '페이트 스테이 나이트의 두 번째 루트인 ''무한의 검제''를 다룬 작품.', '페이트 스테이 나이트 ubw.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '페이트 제로', '판타지/SF, 액션, 공포/스릴러, 드라마', 'S-', '페이트 스테이 나이트의 10년 전 이야기를 다룬 프리퀄 명작.', '페이트 제로.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '포켓몬스터', '판타지/SF, 액션, 일상', '논외', '세계 최고의 포켓몬 마스터를 꿈꾸는 소년 지우와 파트너 피카츄가 수많은 지방을 여행하며 새로운 포켓몬을 만나고 성장하는 시대를 초월한 국민 애니메이션.', '포켓몬스터.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '푸른상자', '스포츠, 로맨스, 학원', 'S', '배드민턴부에 소속된 남고생이 동경하는 농구부의 에이스 선배 미소녀와 부모님의 인연으로 갑작스럽게 한 집에서 동거하게 되며 벌어지는 청춘 스포츠 로맨스.', '푸른상자.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '플라스틱 메모리즈', '판타지/SF, 로맨스, 드라마', 'A', '인간과 똑같은 감정을 가진 수명이 정해진 안드로이드 ''기프티아''의 수거 업무를 담당하는 소년과 안드로이드 소녀의 가슴 아픈 SF 로맨스.', '플라스틱 메모리즈.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '하이큐!!', '스포츠, 코미디, 학원', 'A+', '단신이라는 신체적 한계를 압도적인 점프력과 열정으로 극복하는 카라스노 고등학교 배구부의 뜨거운 전국 대회 도전기를 그린 최고의 스포츠 애니메이션.', '하이큐.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '학교생활!', '공포/스릴러, 일상, 학원', 'B+', '좀비 아포칼립스로 멸망해버린 세계에서, 학교 옥상에서 캠핑하며 살아가는 ''학교생활부'' 소녀들의 잔혹한 서바이벌.', '학교생활.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '한다군', '코미디, 일상, 학원', 'C', '서예가로서 천재적인 재능을 가졌으나 극심한 피해망상으로 전교생이 자신을 미워한다고 오해하는 고등학생 한다 군의 착각 개그 코미디.', '한다군.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '한밤중 하트튠', '로맨스, 코미디, 학원', 'C', '심야 라디오 방송을 통해 위로를 받았던 남고생이 고등학교 방송부에서 만난 목소리가 닮은 4명의 미소녀 부원 중 진짜 라디오 진행자였던 그녀를 찾아가는 학원 러브 코미디.', '한밤중 하트튠.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '할아버지 할머니 회춘하다', '판타지/SF, 코미디, 로맨스, 일상', 'B-', '평생을 서로 사랑하며 살아온 시골의 노부부가 어느 날 아침 눈을 떠보니 리즈 시절의 젊고 아름다운 육체로 회춘하며 벌어지는 훈훈한 일상 코미디.', '할아버지 할머니 회춘하다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '현자의 손자', '판타지/SF, 액션, 코미디', 'D', '이세계로 환생해 전설적인 영웅 ''현자''의 밑에서 자란 소년이 상식을 초월한 마법 능력을 얻었으나, 세상 물정을 전혀 몰라 마법 아카데미에 입학해 벌어지는 먼치킨 판타지.', '현자의 손자.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '혈계전선', '판타지/SF, 액션, 코미디', 'C+', '이계와 현세가 융합해 안개에 싸인 뉴욕을 배경으로, 세계의 균형을 유지하기 위해 암약하는 비밀 결사 ''라이브라''의 화려한 액션 판타지.', '혈계전선.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '호리미야', '로맨스, 코미디, 일상, 학원', 'A', '학교에서는 화려하지만 집에서는 소박한 훈녀와, 학교에서는 음침하지만 실제로는 피어싱과 문신을 한 미소년이 서로의 비밀을 공유하며 가까워지는 청춘 로맨스.', '호리미야.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '환생했는데 제7왕자라 내 맘대로 마술을 연마합니다', '판타지/SF, 액션, 코미디', 'C+', '마술 재능이 부족해 비참하게 죽은 마술사가 엄청난 마력 재능을 가진 왕국의 제7왕자로 환생해 오직 마술 탐구만을 위해 폭주하는 먼치킨 판타지.', '환생했는데 제7왕자라 내 맘대로 마술을 연마합니다.jpg');
insert into t_anime(no, title, genre, grade, story, poster)
 values(seq_t_anime_no.nextval, '휴일의 악당', '판타지/SF, 일상, 코미디', 'B+', '지구를 침략하려는 악의 조직의 고위 간부인 ''장군''이, 일할 때는 냉혹하지만 휴일에는 철저히 일을 쉬며 동물원에서 판다를 구경하고 힐링하는 본격 휴일 예능 코미디.', '휴일의 악당.jpg');

commit;

-- 확인 1 : 190 이 나와야 한다
select count(*) from t_anime;

-- 확인 2 : 장르 필터 예 (111 이 나와야 한다)
select count(*) from t_anime where genre like '%판타지/SF%';

-- 확인 3 : 전체 보기
select * from t_anime order by no;
