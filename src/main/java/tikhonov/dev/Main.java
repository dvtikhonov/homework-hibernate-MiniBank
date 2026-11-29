package tikhonov.dev;

import tikhonov.dev.config.ApplicationConfiguration;
import tikhonov.dev.console.OperationsConsoleListener;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


/**
 * Точка входа: поднимает Spring-контекст и запускает консольный цикл.
 */
public final class Main {

    /**
     * Закрытый конструктор: у класса только статические точки входа.
     */
    private Main() {
    }

    /**
     * Вызывается из тестов до создания контекста. Сейчас дополнительных настроек нет.
     */
    public static void silenceForTests() {
    }

    /**
     * Поднимает Spring-контекст и запускает консольный цикл.
     *
     * @param args не используются
     */
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(ApplicationConfiguration.class)) {
            context.getBean(OperationsConsoleListener.class).listen();
        } catch (RuntimeException ex) {
            System.out.println("Error: " + rootMessage(ex));
            System.exit(1);
        }
    }


    /**
     * Достает текст корневой причины, чтобы в консоль не попал весь стек.
     *
     * @param error исходное исключение
     * @return сообщение корневой причины или её строковое представление
     */
    private static String rootMessage(Throwable error) {
        Throwable current = error;
        while (current.getCause() != null && current.getCause() != current) {
            current = current.getCause();
        }
        String message = current.getMessage();
        if (message == null || message.isBlank()) {
            return current.toString();
        }
        return message;
    }
}