```mermaid
graph TD
    subgraph Frontend
        A[React UI]
    end

    subgraph Backend
        B[Spring Boot REST API]
    end

    subgraph Database
        C[PostgreSQL]
    end

    subgraph External
        D[PowerShell Scripts]
    end

    A -- HTTP/S --> B
    B -- JDBC --> C
    B -- ProcessBuilder --> D
```
