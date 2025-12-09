package twentuoneh.ru.telegrambotpgvectorexample.exception;

public class TelegramApiException extends RuntimeException {
    private final Integer errorCode;

    public TelegramApiException(String message) {
        super(message);
        this.errorCode = null;
    }

    public TelegramApiException(Integer errorCode, String description) {
        super("Telegram error " + errorCode + ": " + description);
        this.errorCode = errorCode;
    }

    public TelegramApiException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = null;
    }

    public Integer getErrorCode() {
        return errorCode;
    }
}
