public class LogMonitor implements DownloadObserver {
    private String downloadName;

    public LogMonitor(String downloadName) {
        this.downloadName = downloadName;
    }

    @Override
    public void update(int progress, String status) {
        // Виводимо повідомлення в лог лише при важливих змінах
        if (status.equals("Completed") || status.equals("Error") || progress == 0) {
            System.out.println("--- LOG --- " + downloadName + " is now: " + status);
        }
    }
}