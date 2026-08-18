package ai_intergration.practice_smartbookingassitant.controller;

import ai_intergration.practice_smartbookingassitant.model.dto.request.ChatRequest;
import ai_intergration.practice_smartbookingassitant.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @PostMapping
    public String createBooking(@Valid @RequestBody ChatRequest chatRequest){
        return bookingService.createBooking(chatRequest);
    }


}
