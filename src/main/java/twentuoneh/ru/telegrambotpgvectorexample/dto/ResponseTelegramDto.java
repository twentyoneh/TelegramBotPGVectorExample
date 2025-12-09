package twentuoneh.ru.telegrambotpgvectorexample.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseTelegramDto {
    Long chatId;
    String responseText;
}
