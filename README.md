## 프로젝트

## Getting Started

### Prerequisites

#### Running Docker Containers

`local` profile 로 실행하기 위하여 인프라가 설정되어 있는 Docker 컨테이너를 실행해주셔야 합니다.

```bash
docker-compose up -d
```

## 명세서

### API 명세서

[명세서](specification\api\APIDOC.md)

### ERD

[ERD](specification\erd\ERD.md)

### 인프라 구성도

```mermaid
graph LR
    subgraph Host["사용자 기기"]
        User[클라이언트]
    end

    subgraph Docker["Docker 환경"]
        App["서버"]
        MySQL[("DB")]
    end

    User -- "요청" --> App
    App -- "내부 네트워크" --> MySQL
    
    style App fill:#85C1E9,stroke:#333,stroke-width:2px
    style MySQL fill:#f9f,stroke:#333,stroke-width:2px
```