package ЛР7;

public class DownloadCoordinator implements DownloadMediator {
    private DownloadButton button;
    private DownloadProgress progressDisplay;
    private DownloadTask task;

    public void setButton(DownloadButton button) { this.button = button; }
    public void setProgressDisplay(DownloadProgress progressDisplay) { this.progressDisplay = progressDisplay; }
    public void setTask(DownloadTask task) { this.task = task; }

    @Override
    public void notify(DownloadComponent component, String event) {
        notify(component, event, -1);
    }

    @Override
    public void notify(DownloadComponent component, String event, int data) {
        System.out.println("\n[КООРДИНАТОР] Подія: " + event + " від " + component.name);
        
        if (component == button) {
            if (event.equals("START_CLICKED")) {
                task.receive("START");
                button.receive("SET_PAUSE");
            } else if (event.equals("PAUSE_CLICKED")) {
                task.receive("PAUSE");
                button.receive("SET_START");
            }
        } 

        else if (component == task) {
            if (event.equals("PROGRESS_UPDATE")) {
                progressDisplay.receive("PROGRESS:" + data);
            } else if (event.equals("COMPLETED")) {
                button.receive("SET_START"); 
                progressDisplay.receive("INFO: Завантаження завершено!");
            }
        }
    }
}