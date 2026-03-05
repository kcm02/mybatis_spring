# MyBatis CRUD

## 📌 프로젝트 소개

MyBatis 기반으로 기본적인 CRUD 기능을 구현한 간단한 Todo 관리 예제입니다.
SI/SM 환경에서 MyBatis를 자주 사용한다는 점을 고려해, XML 매퍼 구조와 SQL 중심 개발 방식을 이해하기 위해 구현했습니다.

---

## 🛠 기술 스택

* Java
* Spring Boot
* MyBatis
* H2
* Gradle

---

## 📂 프로젝트 구조

```
Controller
  └── TodoController

Service
  └── TodoService

Mapper
  └── TodoMapper (Interface)

Domain
  └── Todo

TodoMapper.xml (SQL 정의)
```

### ✔ 구조 설명

* **Controller → Service → Mapper → DB** 구조로 계층을 분리했습니다.
* SQL은 XML 매퍼에서 관리하여 비즈니스 로직과 분리했습니다.
* `#{}` 바인딩 방식을 사용하여 SQL Injection을 방지했습니.

---

## 🗄 DB 테이블 구조

```sql
CREATE TABLE todo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    completed BOOLEAN DEFAULT FALSE
);

---

## 📌 주요 기능

### 1️⃣ 전체 조회

```xml
<select id="findAll" resultType="Todo">
  SELECT * FROM todo
</select>
```

### 2️⃣ 단건 조회

```xml
<select id="findById" parameterType="long" resultType="Todo">
  SELECT * FROM todo WHERE id = #{id}
</select>
```

### 3️⃣ 등록

```xml
<insert id="insert" parameterType="Todo"
        useGeneratedKeys="true" keyProperty="id">
  INSERT INTO todo (title, completed)
  VALUES (#{title}, #{completed})
</insert>
```

* `useGeneratedKeys="true"`를 통해 DB에서 생성된 PK 값을 객체에 자동 매핑하도록 설정했습니다.

### 4️⃣ 수정

```xml
<update id="update" parameterType="Todo">
  UPDATE todo
  SET title = #{title}, completed = #{completed}
  WHERE id = #{id}
</update>
```

### 5️⃣ 삭제

```xml
<delete id="delete" parameterType="long">
  DELETE FROM todo WHERE id = #{id}
</delete>
```

---

## 🎯 구현 의도 및 학습 포인트

* MyBatis XML 매퍼 기반 SQL 작성 방식 이해
* parameterType / resultType 개념 학습
* useGeneratedKeys 옵션 동작 방식 이해
* 계층형 아키텍처에서 Mapper의 역할 이해
* 유지보수 관점에서 SQL 분리의 장점 경험

---

## 🚀 실행 방법

1. 프로젝트 클론
2. DB 실행 (application.yml에 설정된 DB 확인)
3. 서버 실행
4. Postman 또는 브라우저를 통해 API 테스트

