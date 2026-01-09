import java.util.ArrayList;
import java.util.List;

public class Download {
    private final List<DownloadObserver> observers = new ArrayList<>();
    private final String fileName;
    private int progress = 0;
    private String status = "Pending";

    public Download(String fileName) {
        this.fileName = fileName;
        System.out.println("Download started for: " + fileName);
    }

  
    public void attach(DownloadObserver observer) {
        observers.add(observer);
        observer.update(this.progress, this.status); 
    }

   
    public void detach(DownloadObserver observer) {
        observers.remove(observer);
    }

  
    private void notifyObservers() {
        for (DownloadObserver observer : observers) {
            observer.update(this.progress, this.status);
        }
    }


    public void simulateProgress(int newProgress) {
        if (newProgress >= 0 && newProgress <= 100) {
            this.progress = newProgress;
            this.status = "Downloading";

            if (this.progress == 100) {
                this.status = "Completed";
            }
        } else if (newProgress < 0) {
             this.progress = 0;
             this.status = "Error";
        }
        

        notifyObservers(); 
    }
}