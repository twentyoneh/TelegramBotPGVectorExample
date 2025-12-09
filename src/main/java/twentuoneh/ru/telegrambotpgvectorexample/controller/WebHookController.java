package twentuoneh.ru.telegrambotpgvectorexample.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.telegram.telegrambots.meta.api.objects.Update;
import twentuoneh.ru.telegrambotpgvectorexample.dto.UpdateDto;
import twentuoneh.ru.telegrambotpgvectorexample.service.TelegramUpdateHandler;

@RestController
@RequestMapping("/telegram")
public class WebHookController {
    private final TelegramUpdateHandler handler;
    private static final Logger log = LoggerFactory.getLogger(WebHookController.class);

    public WebHookController(TelegramUpdateHandler handler) {
        this.handler = handler;
    }

    @PostMapping("/webhook")
    public ResponseEntity<?> onUpdate(@RequestBody UpdateDto body) {
        log.info("Данные для обработки chatId: {}, text: {}", body.getMessage().getChat().getId(), body.getMessage().getText());
        return handler.handle(body);
    }


}
