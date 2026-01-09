public class DownloadManagerDemo {
    
    public static void main(String[] args) {
        
        System.out.println("--- DOWNLOAD MANAGER DEMO (Observer Pattern) ---");
        

        Download fileA = new Download("Big_File.iso");


        DownloadObserver progressBar = new ProgressBar("Big_File.iso");
        DownloadObserver logMonitor = new LogMonitor("Big_File.iso");


        fileA.attach(progressBar);
        fileA.attach(logMonitor);

        System.out.println("\n--- Процес завантаження ---");
        
        fileA.simulateProgress(10);
        

        DownloadObserver shortProgress = (p, s) -> System.out.println("SHORT UPDATE: " + p + "%");
        fileA.attach(shortProgress);

        fileA.simulateProgress(50);
        fileA.simulateProgress(85);
        

        fileA.simulateProgress(100); 

        System.out.println("\n--- Друге завантаження з помилкою ---");

        Download fileB = new Download("Small_Photo.jpg");
        ProgressBar progressBarB = new ProgressBar("Small_Photo.jpg");
        fileB.attach(progressBarB);
        
        fileB.simulateProgress(20);
        fileB.simulateProgress(-1);
    }
}