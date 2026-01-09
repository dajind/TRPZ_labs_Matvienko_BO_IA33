package ЛР8;

import java.util.ArrayList;
import java.util.List;

public class DownloadGroup extends DownloadComponent {
    
    private List<DownloadComponent> children = new ArrayList<>();

    public DownloadGroup(String name) {
        super(name);
    }

    public void add(DownloadComponent component) {
        children.add(component);
    }

    public void remove(DownloadComponent component) {
        children.remove(component);
    }

    @Override
    public void start() {
        System.out.println("--- Starting Group: " + name + " ---");
        status = "Downloading";
        for (DownloadComponent component : children) {
            component.start();
        }
    }

    @Override
    public void pause() {
        System.out.println("--- Pausing Group: " + name + " ---");
        status = "Paused";
        for (DownloadComponent component : children) {
            component.pause();
        }
    }

    @Override
    public void complete() {
        System.out.println("--- Completing Group: " + name + " ---");
        status = "Completed";
        for (DownloadComponent component : children) {
            component.complete();
        }
    }

    @Override
    public void displayStatus() {
        System.out.println("\n[GROUP STATUS] " + name + " | Status: " + status);
        for (DownloadComponent component : children) {
            component.displayStatus();
        }
    }
}