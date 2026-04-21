Kịch bản lỗi 1: Sai vị trí lưu ảnh avatar
Nếu ảnh không đặt trong src/main/resources/static/images mà đặt sai thư mục 
(ví dụ: templates hoặc ngoài project)
→ HTML không load được ảnh → hiển thị lỗi hoặc ảnh bị vỡ

Kịch bản lỗi 2: Thiếu dependency Spring Web
Nếu quên thêm spring-boot-starter-web trong build.gradle
→ Ứng dụng không chạy được Controller (@Controller, @GetMapping)
→ Lỗi khi start project

Kịch bản lỗi 3: Xung đột Port
Nếu cấu hình server.port=8081 nhưng port này đã được ứng dụng khác sử dụng
→ Lỗi: Port already in use
→ Server không khởi động

Kịch bản lỗi 4: Sai Context Path
Nếu cấu hình server.servlet.context-path=/med-manager nhưng truy cập sai URL 
(ví dụ: /doctors thay vì /med-manager/doctors)
→ 404 Not Found

Kịch bản lỗi 5: Sai đường dẫn form action
Nếu trong HTML form dùng sai action URL
→ Submit không gọi đúng controller → không thêm/sửa dữ liệu



