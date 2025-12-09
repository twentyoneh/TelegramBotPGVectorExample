package twentuoneh.ru.telegrambotpgvectorexample.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import twentuoneh.ru.telegrambotpgvectorexample.dto.ResponseTelegramDto;
import twentuoneh.ru.telegrambotpgvectorexample.dto.TelegramApiResponse;
import twentuoneh.ru.telegrambotpgvectorexample.exception.TelegramApiException;

import java.util.Map;

@Service
public class TelegramSender {
    private final WebClient  webClient;
    private final String botToken;
    private static final Logger log = LoggerFactory.getLogger(TelegramSender.class);

    public TelegramSender(
            @Value("${telegram.api-url}") String apiUrl,
            @Value("${telegram.bot-token}") String botToken
    ) {
        this.botToken = botToken;
        this.webClient = WebClient.builder()
                .baseUrl(apiUrl + "bot" + botToken)
                .build();
    }

    public ResponseTelegramDto sendMessage(Long chatId, String text){
        Map<String, Object> body = Map.of(
                "chat_id", chatId,
                "text", text
        );

        try{
            TelegramApiResponse telegramResponse = webClient.post()
                    .uri("/sendMessage")
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(TelegramApiResponse.class)
                    .block();

            if(telegramResponse == null){
                log.error("TelegramApiResponse is null");
                throw new TelegramApiException("Empty response from Telegram API");
            }

            if(!telegramResponse.isOk()){
                log.error("Error response from Telegram API: {}", telegramResponse);
                throw new TelegramApiException(telegramResponse.getErrorCode(), telegramResponse.getDescription());
            }

            return ResponseTelegramDto.builder()
                    .chatId(chatId)
                    .responseText("Сообщение успешно отправлено: " + text)
                    .build();
        } catch (WebClientResponseException e) {
            log.error("HTTP 4xx/5xx Error response from Telegram API: {}", e.getResponseBodyAsString());
            throw new TelegramApiException("HTTP Error response from Telegram API", e);
        } catch (Exception e) {
            log.error("Unexpected error when sending to Telegram", e);
            throw new TelegramApiException("Unexpected error when sending to Telegram", e);
        }
    }
}
