package twentuoneh.ru.telegrambotpgvectorexample.dto;

import lombok.Data;

@Data
public class TelegramApiResponse {
    private boolean ok;
    private Integer errorCode;
    private String description;
    // можешь добавить поле result, если оно тебе нужно
    // private TelegramMessage result;
}
