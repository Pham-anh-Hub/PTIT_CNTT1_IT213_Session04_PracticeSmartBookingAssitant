package ai_intergration.practice_smartbookingassitant.model.dto.request;


import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookingRequestDTO {
    @NotBlank(message = "Khu vực cần đặt phòng không được để trống")
    private String area;
    @NotBlank(message = "Loại phòng cần đặt không để trống")
    private String roomType;
    @NotBlank(message = "Tên khách hàng vui lòng không để trống")
    private String customerName;
    @NotNull(message = "Số lượng khách hàng không để trống")
    private Integer guests;
    @NotNull(message = "Ngày checkin không để trống")
    private LocalDateTime checkinDay;
    @NotNull(message = "Thời gian checkout không để trống")
    @FutureOrPresent(message = "Vui lòng nhập ngày checkout hợp lệ ")
    private LocalDateTime checkoutDay;
    @NotNull(message = "Vui lòng nhập ngân sách của bạn")
    private Double budget;

}
