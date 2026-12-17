# Bài tập 2 (SS06): Service Quản lý Bệnh nhân (Patient-Service)

## Nội dung chính
- Microservice `patient-service` chạy trên port `8081`, kết nối PostgreSQL (`patient_db`) và đăng ký làm Eureka Client tới `http://localhost:8761/eureka/`.
- Entity `Patient` gồm đầy đủ các trường: `id`, `fullName`, `dateOfBirth`, `gender`, `phoneNumber`, `address`, `medicalHistory`.
- API:
  - `POST /api/v1/patients`: Thêm mới bệnh nhân vào cơ sở dữ liệu.
  - `GET /api/v1/patients`: Lấy danh sách bệnh nhân.
  - `GET /api/v1/patients/{id}`: Lấy thông tin chi tiết bệnh nhân theo ID (phục vụ kiểm tra từ `appointment-service`).

## Cách chạy và kiểm tra
1. Tạo database PostgreSQL `patient_db` (tham khảo `init-db.sql`).
2. Khởi động `medical-discovery-server` (SS06 Ex1).
3. Khởi động `patient-service`:
   ```bash
   cd patient-service
   mvn spring-boot:run
   ```
4. Test API:
   ```bash
   curl -X POST http://localhost:8081/api/v1/patients \
     -H "Content-Type: application/json" \
     -d '{"fullName":"Nguyen Van A","dateOfBirth":"1995-05-20","gender":"Male","phoneNumber":"0901234567","address":"123 Le Loi, TP.HCM","medicalHistory":"Di ung thuoc khang sinh"}'
   ```
