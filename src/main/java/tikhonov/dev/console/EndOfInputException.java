package tikhonov.dev.console;

/**
 * Ввод закончился (EOF) до завершения команды. Состояние счетов при этом не меняется.
 */
public class EndOfInputException extends RuntimeException {

    /**
     * Создает исключение без сообщения: обработчик различает его по типу.
     */
    public EndOfInputException() {
        super();
    }
}
