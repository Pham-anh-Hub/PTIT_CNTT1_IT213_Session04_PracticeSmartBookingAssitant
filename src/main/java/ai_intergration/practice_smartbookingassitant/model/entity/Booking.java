package ai_intergration.practice_smartbookingassitant.model.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // khu vực/khách sạn, loại phòng, số khách, ngày nhận phòng, ngày trả phòng, ngân sách
    private String area;
    private String roomType;
    private String customerName;
    private Integer guests;
    private LocalDateTime checkinDay;
    private LocalDateTime checkoutDay;
    private Double budget;
    private LocalDateTime createdDate;
}
