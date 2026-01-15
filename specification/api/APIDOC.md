# 항해 99 - 2주차 백엔드 서버 API 명세서

본 문서는 항해 99 백엔드 라이트 2주차 과제의 REST API 명세서입니다.  

---

## 기본 정보

- Base URL: http://localhost:8080  
- API Version: v1.0.0  
- Content-Type: application/json  

---

## 1. 상품 조회 API

### 1-1. 전체 상품 조회

- URL: /product  
- Method: GET  
- Description: 전체 상품 목록을 조회합니다.

#### Request
- Path Parameter: 없음  
- Query Parameter: 없음  
- Body: 없음  

#### Response (200 OK)

```json
[
  {
    "id": 1,
    "name": "상품명",
    "price": 10000,
    "stock": 50
  }
]
```

---

### 1-2. 특정 상품 조회

- URL: /product/{id}  
- Method: GET  
- Description: 특정 ID의 상품 정보를 조회합니다.

#### Request

| 구분 | 이름 | 타입 | 필수 | 설명 |
|---|---|---|---|---|
| Path | id | int64 | O | 상품 ID |

#### Response (200 OK)

```json
{
  "id": 1,
  "name": "상품명",
  "price": 10000,
  "stock": 50
}
```

---

## 2. 사용자 포인트 조회 API

### 2-1. 사용자 조회

- URL: /user/{id}  
- Method: GET  
- Description: 특정 ID의 사용자 정보를 조회합니다.

#### Request

| 구분 | 이름 | 타입 | 필수 | 설명 |
|---|---|---|---|---|
| Path | id | int64 | O | 사용자 ID |

#### Response (200 OK)

```json
{
  "id": 1,
  "name": "사용자명",
  "point": 5000
}
```

---

## 3. 사용자 포인트 충전 API

### 3-1. 사용자 포인트 충전

- URL: /user/{id}  
- Method: PATCH  
- Description: 사용자의 포인트를 충전합니다.

#### Request

| 구분 | 이름 | 타입 | 필수 | 설명 |
|---|---|---|---|---|
| Path | id | int64 | O | 사용자 ID |
| Query | point | int64 | O | 충전 포인트 |

#### Response (200 OK)

```json
{
  "id": 1,
  "name": "사용자명",
  "point": 15000
}
```

---

## 4. 주문 / 결제 API

### 4-1. 주문 생성

- URL: /order  
- Method: POST  
- Description: 상품 주문 및 결제를 진행합니다.

#### Request Body

```json
{
  "userId": 1,
  "productId": 2,
  "quantity": 3
}
```

| 필드명 | 타입 | 필수 | 설명 |
|---|---|---|---|
| userId | int64 | O | 사용자 ID |
| productId | int64 | O | 상품 ID |
| quantity | int64 | O | 주문 수량 |

#### Response (200 OK)

```json
"OK"
```

---

## 5. 공통 데이터 모델

### User

```json
{
  "id": 1,
  "name": "사용자명",
  "point": 10000
}
```

### Product

```json
{
  "id": 1,
  "name": "상품명",
  "price": 10000,
  "stock": 50
}
```

### OrderRequest

```json
{
  "userId": 1,
  "productId": 2,
  "quantity": 3
}
```
