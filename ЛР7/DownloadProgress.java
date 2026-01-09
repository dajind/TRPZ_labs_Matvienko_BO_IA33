package ЛР7;

public class DownloadProgress extends DownloadComponent {
    private int currentProgress = 0;

    public DownloadProgress(DownloadMediator mediator, String name) {
        super(mediator, name);
    }

    // Реакція: отримуємо оновлення прогресу від Посередника
    @Override
    public void receive(String message) {
        if (message.startsWith("PROGRESS:")) {
            try {
                int progress = Integer.parseInt(message.substring(9));
                this.currentProgress = progress;
                // Візуалізація прогресу
                String bar = "█".repeat(progress / 5);
                String padding = " ".repeat(20 - (progress / 5));
                System.out.println(String.format(">> %-15s | [%s%s] %d%%", name, bar, padding, progress));
                
            } catch (NumberFormatException e) {
                System.out.println(name + " Ошибка: Неправильний формат прогресу.");
            }
        } else {
            System.out.println(name + " отримав повідомлення: " + message);
        }
    }
}