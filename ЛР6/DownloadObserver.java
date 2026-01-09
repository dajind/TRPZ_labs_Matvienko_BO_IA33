public interface DownloadObserver {
    /**
     * Метод, який викликається для сповіщення про зміну стану завантаження.
     * @param progress поточний відсоток прогресу (0-100)
     * @param status поточний стан (наприклад, "Downloading", "Completed", "Error")
     */
    void update(int progress, String status);
}