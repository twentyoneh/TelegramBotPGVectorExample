package twentuoneh.ru.telegrambotpgvectorexample.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MessageDto {
    @JsonProperty("message_id")
    private Long messageId;
    private UserDto from;
    private ChatDto chat;
    private Long date;
    private String text;
    private List<MessageEntityDto> entities;
}
