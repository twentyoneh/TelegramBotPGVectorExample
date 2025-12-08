package twentuoneh.ru.telegrambotpgvectorexample.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class TelegramSender {
    private final WebClient  webClient;
    private final String botToken;

    public TelegramSender(
            @Value("${telegram.api-url}") String apiUrl,
            @Value("${telegram.bot-token}") String botToken
    ) {
        this.botToken = botToken;
        this.webClient = WebClient.builder()
                .baseUrl(apiUrl + "/bot" + botToken)
                .build();
    }

    public Mono<Void> sendMessage(Long chatId, String text){
        Map<String, Object> body = Map.of(
                "chat_id", chatId,
                "text", text
        );

        return webClient.post()
                .uri("/sendMessage")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .doOnNext(resp -> System.out.println("Telegram response: " + resp))
                .then();
    }
}
