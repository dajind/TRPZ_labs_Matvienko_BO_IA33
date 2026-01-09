package ЛР8;
public abstract class DownloadComponent {
    protected String name;
    protected String status = "Pending";

    public DownloadComponent(String name) {
        this.name = name;
    }

    public abstract void start();
    public abstract void pause();
    public abstract void complete();
    
    public void displayStatus() {
        System.out.println(name + " | Status: " + status);
    }
}