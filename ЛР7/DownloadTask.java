package ЛР7;

public class DownloadTask extends DownloadComponent {
    private boolean isDownloading = false;
    private int progress = 0;

    public DownloadTask(DownloadMediator mediator, String name) {
        super(mediator, name);
    }
    
    public void simulateProgressStep(int step) {
        if (isDownloading) {
            progress = Math.min(100, progress + step);
            
            System.out.println(name + " оновлює прогрес до " + progress + "%");
            // Сповіщаємо Посередника, що змінився стан
            mediator.notify(this, "PROGRESS_UPDATE", progress); 

            if (progress == 100) {
                isDownloading = false;
                mediator.notify(this, "COMPLETED");
            }
        }
    }

    @Override
    public void receive(String message) {
        if (message.equals("START")) {
            this.isDownloading = true;
            if (this.progress == 100) this.progress = 0; 
            System.out.println(name + " отримав команду: СТАРТ.");
        } else if (message.equals("PAUSE")) {
            this.isDownloading = false;
            System.out.println(name + " отримав команду: ПАУЗА.");
        }
    }
}