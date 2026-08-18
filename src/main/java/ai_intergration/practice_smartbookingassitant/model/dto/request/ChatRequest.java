package ai_intergration.practice_smartbookingassitant.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ChatRequest {
    @NotBlank(message = "Không để trống tin nhắn")
    private String message;
}
