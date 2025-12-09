package twentuoneh.ru.telegrambotpgvectorexample.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import twentuoneh.ru.telegrambotpgvectorexample.dto.UpdateDto;

@Service
public class TelegramUpdateHandler {
    private final EmbeddingService embeddingService;
    private final VectorSearchService vectorSearchService;
    private final LlmService llmService;
    private final TelegramSender telegramSender;
    private static final Logger log = LoggerFactory.getLogger(TelegramUpdateHandler.class);

    public TelegramUpdateHandler(EmbeddingService embeddingService,
                                 VectorSearchService vectorSearchService,
                                 LlmService llmService,
                                 TelegramSender telegramSender) {
        this.embeddingService = embeddingService;
        this.vectorSearchService = vectorSearchService;
        this.llmService = llmService;
        this.telegramSender = telegramSender;
    }

    public ResponseEntity<?> handle(UpdateDto update) {

        var chatId = update.getMessage().getChat().getId();
        var text = update.getMessage().getText();
        //--- Отправка сообщения реализована
        var response = telegramSender.sendMessage(chatId, text);
        log.info("Ответ от Telegram API: {}", response);
        return ResponseEntity.ok(response);
//        response

//        if (update.getMessage() == null || update.getMessage().getText() == null) {
//            return;
//        }
//
//        String text = update.getMessage().getText();
//        Long chatId = update.getMessage().getChatId();
//
//        telegramSender.sendMessage(chatId, text);

//        double[] queryEmbedding = embeddingService.embed(text);
//        var contextItems = vectorSearchService.search(queryEmbedding, 5);
//        String context = buildContextText(contextItems);
//        String answer = llmService.answer(text, context);
//        telegramSender.sendMessage(chatId, answer);
    }

//    private String buildContextText(List<ClinicFaqItem> items) {
//        StringBuilder sb = new StringBuilder();
//        for (var item : items) {
//            sb.append("Вопрос: ").append(item.getQuestion()).append("\n");
//            sb.append("Ответ: ").append(item.getAnswer()).append("\n\n");
//        }
//        return sb.toString();
//    }
}
