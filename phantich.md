Trong trường hợp:

"Chỉ người tạo ra một tác vụ mới được phép xóa tác vụ đó"

nên ưu tiên sử dụng @PreAuthorize thay vì @Secured.

1. @Secured

@Secured chỉ kiểm tra role đơn giản:

@Secured("ROLE_PO")

hoặc

@Secured({"ROLE_DEV","ROLE_QA"})

Nó không hỗ trợ SpEL (Spring Expression Language) nên không thể kiểm tra dữ liệu động như:

taskId trong URL
username đang đăng nhập
người tạo task trong database

Ví dụ không thể làm:

@Secured("task creator == current user")
2. @PreAuthorize

@PreAuthorize hỗ trợ SpEL nên có thể:

kiểm tra role
kiểm tra username
gọi service bean
kiểm tra tham số của method

Ví dụ:

@PreAuthorize("@taskService.isTaskOwner(#taskId, authentication.name)")

hoặc

@PreAuthorize("hasRole('PO')")

hoặc kết hợp:

@PreAuthorize(
"hasRole('PO') or @taskService.isTaskOwner(#taskId, authentication.name)"
)
Lý do lựa chọn

Yêu cầu:

Chỉ người tạo task hoặc PO được xóa task

cần:

Lấy taskId
Truy vấn database để biết ai tạo task
So sánh với người đang đăng nhập

Đây là kiểm tra động theo dữ liệu nghiệp vụ nên:

@PreAuthorize phù hợp
@Secured không đáp ứng được