# ERD

## Orders

| Field      | Type        | Null | Key | Default | Extra          |
| ---------- | ----------- | ---- | --- | ------- | -------------- |
| id         | bigint      | NO   | PRI | NULL    | auto_increment |
| order_date | datetime(6) | YES  |     | NULL    |                |
| product_id | bigint      | YES  | MUL | NULL    |                |
| quantity   | bigint      | YES  |     | NULL    |                |
| user_id    | bigint      | YES  | MUL | NULL    |                |


## Product

| Field | Type         | Null | Key | Default | Extra |
| ----- | ------------ | ---- | --- | ------- | ----- |
| id    | bigint       | NO   | PRI | NULL    |       |
| price | bigint       | YES  |     | NULL    |       |
| stock | bigint       | YES  |     | NULL    |       |
| name  | varchar(255) | YES  |     | NULL    |       |

## User

| Field | Type         | Null | Key | Default | Extra |
| ----- | ------------ | ---- | --- | ------- | ----- |
| id    | bigint       | NO   | PRI | NULL    |       |
| point | bigint       | YES  |     | NULL    |       |
| name  | varchar(255) | YES  |     | NULL    |       |

## 관계

![](image.png)

- Order의 user_id는 user의 id 컬럼을, product_id는 product의 id 컬럼을 외래키로 삼음