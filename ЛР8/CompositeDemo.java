package ЛР8;

public class CompositeDemo {
    public static void main(String[] args) {
        
        DownloadComponent fileA = new FileDownload("Document.pdf");
        DownloadComponent fileB = new FileDownload("Archive.zip");
        DownloadComponent fileC = new FileDownload("Video.mp4");
        
        DownloadGroup photoGroup = new DownloadGroup("Photos Backup");
        photoGroup.add(fileA);
        photoGroup.add(fileB);
        
        DownloadGroup highPriority = new DownloadGroup("High Priority");
        highPriority.add(photoGroup);
        highPriority.add(fileC);
        
        System.out.println("--- Демонстрація 1: Робота з Групою ---");
        
        highPriority.start();
        
        System.out.println("\n--- Демонстрація 2: Статус Групи ---");
        highPriority.displayStatus();
        
        System.out.println("\n--- Демонстрація 3: Пауза усієї структури ---");
        highPriority.pause();
        
        System.out.println("\n--- Демонстрація 4: Завершення одного файлу ---");
        fileC.complete();
        
        System.out.println("\n--- Фінальний Статус ---");
        highPriority.displayStatus();
    }
}