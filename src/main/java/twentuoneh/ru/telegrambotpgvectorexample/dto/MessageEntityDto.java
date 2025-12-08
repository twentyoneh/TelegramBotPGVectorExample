package twentuoneh.ru.telegrambotpgvectorexample.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MessageEntityDto {
    private Integer offset;
    private Integer length;
    private String type;
}