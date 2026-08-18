package ai_intergration.practice_smartbookingassitant.service;


import ai_intergration.practice_smartbookingassitant.model.dto.request.BookingRequestDTO;
import ai_intergration.practice_smartbookingassitant.model.dto.request.ChatRequest;
import ai_intergration.practice_smartbookingassitant.model.entity.Booking;
import ai_intergration.practice_smartbookingassitant.repository.BookingRepository;
import jakarta.validation.Valid;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@Validated
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ChatClient chatClient;
    private final BeanOutputConverter<BookingRequestDTO> beanOutputConverter = new BeanOutputConverter<>(BookingRequestDTO.class);

    public BookingService(BookingRepository bookingRepository, ChatClient.Builder chatClient) {
        this.bookingRepository = bookingRepository;
        this.chatClient = chatClient.build();
    }

        public String createBooking(ChatRequest chatRequest){
            String output = chatClient.prompt()
                    .system("""
                Bạn là nhân viên lễ tân, Hôm nay là ngày %s, bạn hãy trích xuất thông tin từ tin nhắn người dùng gửi lên, 
                nhớ là không được bịa ra và chuyển sang đối tượng BookingRequestDTO
                rawTex: %s
                format: {%s}
                """.formatted(
                            LocalDate.now().toString(),
                            chatRequest.getMessage(),
                            beanOutputConverter.getFormat()
                            ))
                    .user(chatRequest.getMessage())
                    .call()
                    .content();
            BookingRequestDTO bookingRequestDTO = beanOutputConverter.convert(output);
            return convertAndBooking(bookingRequestDTO);
        }


        @Transactional
        public String convertAndBooking(@Valid BookingRequestDTO bookingRequest){
            try{
                Booking booking = Booking.builder()
                        .area(bookingRequest.getArea())
                        .customerName(bookingRequest.getCustomerName())
                        .guests(bookingRequest.getGuests())
                        .roomType(bookingRequest.getRoomType())
                        .checkinDay(bookingRequest.getCheckinDay())
                        .checkoutDay(bookingRequest.getCheckoutDay())
                        .budget(bookingRequest.getBudget())
                        .createdDate(LocalDateTime.now())
                        .build();
                bookingRepository.save(booking);
                return "Đặt phòng thành công! Phòng " + booking.getRoomType() + "ngày " + booking.getCheckinDay().format(DateTimeFormatter.BASIC_ISO_DATE);
            } catch (Exception e) {
                return e.getMessage();
            }
        }
}
