Phần 1 - Phân tích logic:
Hãy phân tích sự khác biệt cơ bản giữa cơ chế bảo vệ CSRF dành cho ứng dụng web truyền thống (session-based) và ứng dụng REST API (stateless/token-based).
Giải thích tại sao việc vô hiệu hóa CSRF một cách mù quáng (ví dụ: áp dụng cho cả ứng dụng web truyền thống) có thể dẫn đến những lỗ hổng bảo mật nghiêm trọng.


---
1. Khác biệt về CSRF giữa Web truyền thống và REST API

- Web truyền thống (Session-based): Trình duyệt tự động đính kèm Cookie (chứa JSESSIONID) vào 
mọi request gửi tới server. Kẻ gian có thể lợi dụng cơ chế tự động này để thực hiện cuộc tấn 
công CSRF (Cross-Site Request Forgery) bằng cách lừa người dùng click vào một liên kết độc hại, 
gửi request giả mạo kèm theo cookie hợp lệ của người dùng. Do đó, cần CSRF Token để xác thực 
hành vi.

- REST API (Stateless/Token-based): Ứng dụng di động hoặc Single Page App (SPA) thường lưu mã 
xác thực (JWT, OAuth2 Token) trong bộ nhớ ứng dụng (LocalStorage, SessionStorage hoặc biến ứng 
dụng) và tự đính kèm vào Header (ví dụ: Authorization: Bearer <token>). Vì trình duyệt không 
tự động đính kèm các Token này vào request của trang web khác, cuộc tấn công CSRF không thể 
xảy ra.


2. Nguy cơ khi vô hiệu hóa CSRF mù quáng

Nếu một ứng dụng Web truyền thống (vẫn dùng Cookie/Session để xác thực) bị tắt CSRF bừa bãi, hệ thống sẽ hoàn toàn mất khả năng phân biệt giữa:

Một request hợp pháp do chính người dùng chủ động nhấn trên giao diện hệ thống.

Một request độc hại do một trang web thứ ba kích hoạt ngầm (khi người dùng vô tình truy cập trang web đó).

Kẻ tấn công có thể ép trình duyệt của nạn nhân gửi các lệnh đổi mật khẩu, chuyển tiền, hoặc xóa dữ liệu mà nạn nhân không hề hay biết.