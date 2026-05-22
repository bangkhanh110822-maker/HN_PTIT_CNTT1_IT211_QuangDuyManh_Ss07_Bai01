# Phân tích bài 01

Trong hệ thống hiện tại, mỗi phương thức trong TransactionService đều tự viết code đo thời gian thực thi bằng System.currentTimeMillis(). Điều này làm cho code bị lặp lại ở nhiều nơi vì method nào cũng phải khai báo startTime, endTime rồi tự tính toán thời gian chạy.

Cách làm này gây ra hiện tượng Code Tangling, tức là business logic và logging bị trộn lẫn với nhau trong cùng một phương thức. Ví dụ method processPayment() đáng lẽ chỉ nên xử lý nghiệp vụ thanh toán nhưng lại phải chứa thêm logic đo thời gian và in log hiệu năng.

Ngoài ra việc viết thủ công như vậy còn vi phạm nguyên tắc Single Responsibility Principle (SRP) trong SOLID. Một method lúc này phải thực hiện nhiều trách nhiệm khác nhau như xử lý nghiệp vụ và ghi log hiệu năng thay vì chỉ tập trung vào một nhiệm vụ duy nhất.

Nếu sau này muốn thay đổi cách ghi log hoặc thêm logging cho nhiều method khác thì lập trình viên phải sửa ở rất nhiều nơi khác nhau, gây khó bảo trì và dễ phát sinh lỗi.

Giải pháp phù hợp là sử dụng Spring AOP với @Around Advice để tách phần logging hiệu năng ra khỏi business logic. Aspect sẽ tự động chặn các method trong package service, ghi nhận thời gian bắt đầu trước khi method chạy, cho method thực thi rồi tính toán thời gian kết thúc sau khi method hoàn thành.

Nhờ sử dụng AOP, TransactionService chỉ còn tập trung xử lý nghiệp vụ thanh toán mà không cần chứa code đo thời gian nữa. Điều này giúp code sạch hơn, giảm lặp code, dễ mở rộng và dễ bảo trì hơn.