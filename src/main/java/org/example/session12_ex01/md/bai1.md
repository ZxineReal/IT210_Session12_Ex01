## Tại sao spring-boot-starter-web được gọi là "Starter"?
Starter trong Spring Boot là một dependency “siêu” (curated dependency) được thiết kế để giải quyết vấn đề “dependency hell” của các dự án Java/Spring truyền thống.
spring-boot-starter-web được gọi là Starter vì nó:

- Tự động kéo theo toàn bộ stack cần thiết cho một ứng dụng Web (không cần khai báo từng thư viện nhỏ lẻ).
- Đảm bảo các phiên bản thư viện tương thích với nhau (Spring Boot quản lý phiên bản qua BOM).
- Kích hoạt Auto-configuration: Spring Boot sẽ tự động cấu hình DispatcherServlet, Embedded Tomcat, Jackson, Validation… khi thấy starter này có trong classpath.
### Các dependency không cần khai báo:
- Spring Web MVC
- Validation
- Servlet API
- JSON Processing
- Logging
- Embedded Server