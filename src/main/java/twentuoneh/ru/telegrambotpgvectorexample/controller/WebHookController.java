package twentuoneh.ru.telegrambotpgvectorexample.controller;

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

    public WebHookController(TelegramUpdateHandler handler) {
        this.handler = handler;
    }

    @PostMapping("/webhook")
    public ResponseEntity<Void> onUpdate(@RequestBody UpdateDto body) {
        handler.handle(body); //TODO: доделать эхо
        return ResponseEntity.ok().build();
    }


}
