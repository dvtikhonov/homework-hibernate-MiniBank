package tikhonov.dev.validation;

/**
 * Проверка, что идентификатор сущности положительный.
 */
public final class PositiveIds {

    private PositiveIds() {
    }

    /**
     * @param id   проверяемое значение
     * @param name имя параметра в тексте ошибки
     */
    public static void requirePositiveId(long id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException(name + " must be > 0");
        }
    }
}
