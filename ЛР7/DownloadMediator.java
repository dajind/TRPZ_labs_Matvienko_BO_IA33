package ЛР7;

public interface DownloadMediator {
    /**
     * Сповіщає Посередника про подію без додаткових даних.
     * @param component Об'єкт, який ініціював дію.
     * @param event Тип події (наприклад, "START_CLICKED", "PAUSE_CLICKED").
     */
    void notify(DownloadComponent component, String event);
    
    /**
     * Сповіщає Посередника про подію з числовими даними (наприклад, прогресом).
     * @param component Об'єкт, який ініціював дію.
     * @param event Тип події.
     * @param data Числове значення (наприклад, відсоток прогресу).
     */
    void notify(DownloadComponent component, String event, int data);
}