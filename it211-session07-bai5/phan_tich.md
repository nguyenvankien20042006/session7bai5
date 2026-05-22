## 1. Sơ đồ phân lớp xử lý

```text
Client Request
      │
      ▼
TransactionController
      │
      ▼
TransactionAspect (AOP)
 ├── Kiểm tra tiền âm
 ├── Kiểm tra địa chỉ ví
 ├── Chặn giao dịch > 10,000 USD
 ├── Ghi log giao dịch
      │
      ▼
TransactionService
 └── Chỉ xử lý logic cập nhật giao dịch
      │
      ▼
Database

Nếu có lỗi:
Exception
      │
      ▼
GlobalExceptionHandler
      │
      ▼
JSON Response chuẩn HTTP 400
```

---

# 2. Vai trò từng tầng

## Controller Layer

### Nhiệm vụ

- Nhận request từ client
- Gọi xuống Service
- Trả response cho client

### Không nên xử lý

- Validate nghiệp vụ
- Ghi log
- try-catch thủ công
- Kiểm tra giao dịch lớn

### Mục tiêu

Giữ Controller mỏng và dễ bảo trì.

---

## AOP Layer (Aspect)

### Nhiệm vụ chính

Tách toàn bộ logic phụ ra khỏi Service:

- Kiểm tra số tiền âm
- Kiểm tra độ dài ví nhận
- Chặn giao dịch > 10,000 USD
- Ghi log giao dịch
- Theo dõi ngoại lệ

### Vai trò

Đây là tầng xử lý cross-cutting concerns:

- Validation
- Security
- Logging
- Audit

### Lợi ích

- Không làm rối code Service
- Tái sử dụng dễ dàng
- Dễ mở rộng hệ thống

---

## Service Layer

### Nhiệm vụ

Chỉ giữ logic nghiệp vụ cốt lõi.

Ví dụ:

```java
public void performTransaction(String wallet, double amount) {
    transactionRepository.save(...);
}
```

### Không nên chứa

- Validate
- Logging
- try-catch phức tạp
- Security check

### Mục tiêu

Service phải:

- Ngắn
- Sạch
- Dễ đọc
- Dễ test

---

## GlobalExceptionHandler

### Nhiệm vụ

- Gom toàn bộ exception
- Chuẩn hóa JSON response
- Không để lộ StackTrace

### Ví dụ JSON lỗi

```json
{
  "status": 400,
  "message": "High risk transaction"
}
```

### Lợi ích

- Frontend dễ xử lý
- API đồng nhất
- Tăng bảo mật hệ thống