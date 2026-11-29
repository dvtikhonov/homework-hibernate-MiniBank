package tikhonov.dev.operations;

/**
 * Команды консольного меню.
 */
public enum ConsoleOperationType {
    /** Создать пользователя. */
    USER_CREATE,
    /** Показать всех пользователей. */
    SHOW_ALL_USERS,
    /** Открыть счет. */
    ACCOUNT_CREATE,
    /** Пополнить счет. */
    ACCOUNT_DEPOSIT,
    /** Снять деньги со счета. */
    ACCOUNT_WITHDRAW,
    /** Перевести деньги между счетами. */
    ACCOUNT_TRANSFER,
    /** Закрыть счет. */
    ACCOUNT_CLOSE,
    /** Завершить работу. */
    EXIT
}
