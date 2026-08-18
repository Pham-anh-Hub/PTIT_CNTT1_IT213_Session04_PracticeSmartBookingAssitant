package ai_intergration.practice_smartbookingassitant.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final ChatClient chatClient;

    public GlobalExceptionHandler(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }


    @ExceptionHandler(ConstraintViolationException.class)
    public String handleConstraintViolationException(ConstraintViolationException ex){
        List<String> errors = new ArrayList<>();
        for(ConstraintViolation<?> ve : ex.getConstraintViolations()){
            errors.add(ve.getMessage());
        }
        String promptExcept = """
                Dưới đây là các lỗi mà khách thiếu khi nhập thông tin đặt phòng, bạn hãy format lại và trả lời cho khách hàng 1 cách lịch sự nhé
                %
                """.formatted(errors.stream().collect(Collectors.joining("\n")));
        return chatClient.prompt().user(promptExcept).call().content();
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception e){
        String promptExcept = """
                Dưới đây là các lỗi mà khách thiếu khi nhập thông tin đặt phòng, 
                bạn hãy format lại và trả lời cho khách hàng 1 cách lịch sự nhé
                %
                """.formatted(e.getMessage());
        return chatClient.prompt().user(promptExcept).call().content();

    }



}
