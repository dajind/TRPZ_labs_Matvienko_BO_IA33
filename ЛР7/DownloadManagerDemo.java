package ЛР7;

public class DownloadManagerDemo {
    public static void main(String[] args) {
        System.out.println("--- DEMO: Download Manager (Mediator Pattern) ---\n");

        // 1. Створюємо Посередника
        DownloadCoordinator coordinator = new DownloadCoordinator();

        // 2. Створюємо Компоненти (Колег)
        DownloadButton startPauseButton = new DownloadButton(coordinator, "Кнопка Start/Pause");
        DownloadProgress progressBar = new DownloadProgress(coordinator, "Статус File.zip");
        DownloadTask fileTask = new DownloadTask(coordinator, "File.zip Task");

        // 3. Реєструємо Компоненти у Посереднику
        coordinator.setButton(startPauseButton);
        coordinator.setProgressDisplay(progressBar);
        coordinator.setTask(fileTask);
        
        // 4. СЦЕНАРІЙ ДЕМОНСТРАЦІЇ:
        
        System.out.println("\n--- Крок 1: Натискання СТАРТ ---");
        startPauseButton.click();
        
        System.out.println("\n--- Крок 2: Імітація прогресу (40%) ---");
        fileTask.simulateProgressStep(40);
        
        System.out.println("\n--- Крок 3: Натискання ПАУЗА ---");
        startPauseButton.click(); // Кнопка була 'Pause', стає 'Start'

        System.out.println("\n--- Крок 4: Натискання СТАРТ знову (продовження) ---");
        startPauseButton.click(); // Кнопка була 'Start', стає 'Pause'

        System.out.println("\n--- Крок 5: Завершення завантаження ---");
        fileTask.simulateProgressStep(60); // Досягаємо 100%
        
        System.out.println("\n--- КІНЕЦЬ ДЕМОНСТРАЦІЇ ---");
    }
}