package ЛР8;

public class FileDownload extends DownloadComponent {

    public FileDownload(String name) {
        super(name);
    }

    @Override
    public void start() {
        if (!status.equals("Completed")) {
            status = "Downloading";
            System.out.println("-> " + name + " started download.");
        }
    }

    @Override
    public void pause() {
        if (status.equals("Downloading")) {
            status = "Paused";
            System.out.println("-> " + name + " paused.");
        }
    }

    @Override
    public void complete() {
        if (!status.equals("Completed")) {
            status = "Completed";
            System.out.println("-> " + name + " finished.");
        }
    }
}