public class ProgressBar implements DownloadObserver {
    private String downloadName;

    public ProgressBar(String downloadName) {
        this.downloadName = downloadName;
    }

    @Override
    public void update(int progress, String status) {
        String bar = "=".repeat(progress / 10);
        String padding = " ".repeat(10 - (progress / 10));

        System.out.println(String.format(
            "| %-15s | [%s%s] %d%% | Status: %s",
            downloadName,
            bar,
            padding,
            progress,
            status
        ));
    }
}