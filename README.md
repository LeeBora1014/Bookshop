# 책,보라 (Bookshop)

Java와 Spring Boot를 활용한 도서 쇼핑몰 개인 웹 개발 프로젝트입니다. 회원이 도서를 등록하고 검색하며 장바구니, 주문 및 리뷰 기능을 이용할 수 있도록 구성했습니다.

## 프로젝트 정보

- 개발 기간: 2024.06 ~ 2024.07
- 개발 인원: 1명 (이보라)
- 교육기관: 우리인재개발원
- 담당: 기획, 유스케이스·ERD·화면 설계, 백엔드 및 프론트엔드 개발, 테스트, 발표

## 기술 환경

| 구분 | 기술 |
| --- | --- |
| Backend | Java 17, Spring Boot 3.3.0, Spring Data JPA, QueryDSL 5.0.0, Spring Security, Validation |
| Frontend | Thymeleaf, HTML, CSS, JavaScript, jQuery, Bootstrap 5.3.3 |
| Database | MariaDB |
| Build / Tools | Gradle 8.8, Lombok, ModelMapper 3.1.0, Git/GitHub |

## 주요 기능

- 회원: 회원가입, 로그인, 회원 정보 조회·수정·탈퇴, 아이디 및 비밀번호 찾기, 권한 구분
- 상품: 도서 등록·조회·수정·삭제, 카테고리, 판매 상태 및 재고 관리, QueryDSL 검색 및 페이징
- 이미지: 상품 이미지 등록·수정·삭제 및 로컬 파일 관리
- 장바구니 및 주문: 상품 추가, 수량 변경, 삭제, 선택 주문, 바로 구매, 구매 이력, 주문 취소
- 리뷰: 등록·조회·수정·삭제 및 페이징
- 메인 페이지: REST 방식 비동기 상품 페이징
- 마이페이지: 회원 정보, 등록 상품, 구매 이력 및 작성 리뷰 조회

## 문제 해결 경험

| 문제 | 개선 내용 |
| --- | --- |
| 판매자 이름 변경 시 등록 상품 조회 누락 | 회원 ID를 기준으로 조회하도록 변경 |
| 외래 키 제약으로 상품 삭제 실패 | 연관 데이터 삭제 처리 검토 및 수정 |
| 상품이 남아 있는 카테고리 삭제 | 상품이 존재하면 카테고리 삭제 제한 |
| 이미지 수정·삭제 후 파일 잔존 | 실제 저장 파일 삭제 처리 수정 |
| 품절 상품 구매 및 재고 0 등록 | 구매 제한 및 입력값 검증 |
| 메인 페이지 페이징 | REST 기반 비동기 조회로 변경 |

위 내용은 당시 개발 및 테스트 기록에 기반하며, 공개용 버전에서 전체 기능을 재검증한 결과는 아닙니다.

## 프로젝트 구조

```text
src/main/java/com/example/bookshop/
├── config/       # 보안, MVC, JPA 설정
├── controller/   # 요청 처리
├── service/      # 비즈니스 로직
├── repository/   # JPA 및 QueryDSL 조회
├── entity/       # 데이터 모델
├── dto/          # 데이터 전달 객체
└── constant/     # 권한 및 상태
src/main/resources/
├── templates/    # Thymeleaf 화면
├── static/       # CSS 및 이미지
└── application.properties
```

## 로컬 실행 방법

JDK 17, MariaDB, Gradle Wrapper 다운로드 및 CDN 접근이 가능한 환경이 필요합니다. 아래는 Git Bash 기준입니다.

1. MariaDB에서 `bookshop` 데이터베이스와 해당 DB에 접근 가능한 로컬 계정을 생성합니다.
2. 프로젝트 루트에서 환경변수를 설정합니다. `.env.example`은 예시이며 Spring Boot가 자동으로 읽지 않습니다.

```bash
export DB_URL='jdbc:mariadb://localhost:3306/bookshop'
export DB_USERNAME='bookshop_user'
export DB_PASSWORD='your_local_password'
export BOOKSHOP_UPLOAD_DIR='./uploads'
mkdir -p uploads/product uploads/review
```

3. 실행합니다.

```bash
./gradlew bootRun
```

Windows PowerShell에서는 환경변수를 `$env:DB_USERNAME = 'bookshop_user'` 형식으로 설정하고 `./gradlew.bat bootRun`을 사용합니다. 업로드 경로 변경 시 해당 경로의 product, review 디렉터리를 미리 생성합니다.

4. 브라우저에서 http://localhost:8090 에 접속합니다. 테이블은 Hibernate의 `ddl-auto=update` 설정으로 생성되며 초기 상품 데이터는 포함하지 않습니다. 관리자 기능을 로컬에서 확인하려면 일반 회원을 등록한 후 로컬 DB에서 해당 회원의 role을 ADMIN으로 변경하고 다시 로그인합니다.

## 공개용 정리 및 제한 사항

- 2024년 교육 프로젝트의 보존용 소스입니다. 실제 결제 API 연동 및 운영 배포는 포함하지 않습니다.
- DB 접속 정보와 업로드 경로를 환경변수로 분리하고 개인정보가 포함될 수 있는 디버그 로그를 제거했습니다.
- 공개 관리자 가입 경로를 차단하고 회원가입 시 서버에서 USER 권한을 지정하도록 수정했습니다.
- 출처가 확인되지 않은 메인 배너 사진은 자체 SVG 이미지로 교체하고 Font Awesome 개인 키트 참조를 제거했습니다.
- 기존 CSRF 비활성화, 계정 복구 및 접근 제어 등은 추가 보안 검토가 필요합니다. 실제 개인정보를 입력하거나 인터넷에 서비스로 배포하지 마세요.
- 공개용 정리 후 Gradle 8.8 다운로드가 작업 환경의 네트워크 제한으로 실패하여 빌드 및 실행 검증을 완료하지 못했습니다.

## 배운 점

서비스 전체를 직접 설계하고 구현하면서 계층형 구조와 엔티티 연관관계, 데이터 식별 기준, 파일과 DB 정보의 일관성, 기능별 테스트의 중요성을 학습했습니다.
