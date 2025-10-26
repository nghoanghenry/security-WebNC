# 🔐 Spring Boot + Keycloak Authentication Service

Ứng dụng **Spring Boot Authentication Service** mô phỏng quy trình xác thực người dùng và client thông qua **Keycloak** — một Identity Provider mã nguồn mở hỗ trợ **OpenID Connect (OIDC)** và **OAuth2**.

Ứng dụng chạy cùng **Keycloak** và **MySQL** bằng **Docker Compose**, hỗ trợ test luồng `client_credentials` và `password` grant thông qua **Postman** hoặc **.http file**.

---

## 🧱 Cấu trúc dự án
````
├── docker/
│ ├── docker-compose.yml # Khởi chạy Keycloak + MySQL
│ └── keycloak-import.json # Import realm demo sẵn
├── src/
│ ├── main/java/com/hoang/authservice/
│ │ ├── controller/HelloController.java
│ │ ├── config/SecurityConfig.java
│ │ └── AuthServiceApplication.java
│ └── resources/application.yml
├── test-api.http
└── README.md

````

---

## 1. ⚙️ Yêu cầu môi trường

Cần cài đặt trước:

- [Docker](https://www.docker.com/)
- [Docker Compose](https://docs.docker.com/compose/)
- [Maven](https://maven.apache.org/)
- IDE: **IntelliJ IDEA** hoặc **VS Code**

---

## 2. 🚀 Khởi chạy Keycloak và MySQL

### Bước 1 — Chạy docker-compose
```bash
docker compose up -d
```

Cấu hình trong file:

Keycloak chạy tại: http://localhost:9000

MySQL chạy tại: localhost:3306

Realm mặc định: demo-realm

Client mẫu: demo-client

Client secret: demo-secret

Kiểm tra container:

docker ps

## 3. 🧠 Cấu hình Keycloak

Sau khi container Keycloak chạy xong, truy cập:
👉 http://localhost:9000

Đăng nhập admin mặc định:

Username: admin
Password: admin


Trong realm demo-realm, có sẵn:

Tên	Loại	Ghi chú
demo-client	OpenID Connect	Cho phép client_credentials và password
demo-user	User	Dùng để test password grant
## 4. 🧩 Cấu hình trong Spring Boot

application.yml

spring:
security:
oauth2:
resourceserver:
jwt:
issuer-uri: http://localhost:9000/realms/demo-realm
server:
port: 8080

## 5. ▶️ Chạy ứng dụng Spring Boot

Từ thư mục gốc dự án:

mvn spring-boot:run


Ứng dụng chạy tại:
👉 http://localhost:8080

Test endpoint:

GET /api/hello
Authorization: Bearer <access_token>

## 6. 🧪 Test luồng OIDC với Postman
   🔸 A. Client Credentials Flow (machine-to-machine)

URL

POST http://localhost:9000/realms/demo-realm/protocol/openid-connect/token


Body (x-www-form-urlencoded)

Key	Value
grant_type	client_credentials
client_id	demo-client
client_secret	demo-secret

Kết quả: trả về access_token, dùng token này gọi API /api/hello.

🔸 B. Resource Owner Password Flow (login user)

URL

POST http://localhost:9000/realms/demo-realm/protocol/openid-connect/token


Body (x-www-form-urlencoded)

Key	Value
grant_type	password
client_id	demo-client
client_secret	demo-secret
username	demo-user
password	123456

Kết quả: Trả về access_token gắn với user thật.

## 7. 💡 Test API với file .http

File test-api.http ví dụ:

### Get Access Token (Client Credentials)
POST http://localhost:9000/realms/demo-realm/protocol/openid-connect/token
Content-Type: application/x-www-form-urlencoded

grant_type=client_credentials&
client_id=demo-client&
client_secret=demo-secret

### Call Protected API
GET http://localhost:8080/api/hello
Authorization: Bearer {{access_token}}

## 8. 🔄 Luồng hoạt động Keycloak

Client (ứng dụng) gửi yêu cầu token đến Keycloak.

Keycloak xác thực client (và user nếu có).

Trả về Access Token (JWT).

Ứng dụng Spring Boot nhận token ở header Authorization: Bearer ..., xác thực qua JwtDecoder dựa trên issuer của Keycloak.

Nếu token hợp lệ → cho phép truy cập API.

## 9. 🧹 Dọn dẹp
   cd docker
   docker compose down -v

## 10. 🌐 Truy cập giao diện Keycloak

Admin Console: http://localhost:9000/admin

Realm Account Page: http://localhost:9000/realms/demo-realm/account