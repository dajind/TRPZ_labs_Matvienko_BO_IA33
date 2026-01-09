package ЛР9;

import java.util.concurrent.*;
import java.util.*;

public class Peer {
    private String name;
    private int port;
    private PeerServer server;
    private PeerClient client;
    private Thread serverThread;
    
    private final Map<String, String> ownedChunks = new ConcurrentHashMap<>(); 
    private final Map<String, String> downloadedChunks = new ConcurrentHashMap<>(); 

    public Peer(String name, int port, String initialChunkId, String initialChunkData) {
        this.name = name;
        this.port = port;
        this.server = new PeerServer(port, this);
        this.client = new PeerClient(this);
        
        ownedChunks.put(initialChunkId, initialChunkData); 
    }

    public void start() {
        serverThread = new Thread(server);
        serverThread.start();
    }

    public void stop() {
        if (serverThread != null) {
            serverThread.interrupt();
        }
    }

    public String getChunk(String chunkId) {
        return ownedChunks.get(chunkId);
    }

    public void storeChunk(String chunkId, String chunkData) {
        downloadedChunks.put(chunkId, chunkData);
        System.out.println("Peer " + name + " successfully stored chunk " + chunkId);
    }
    
    public String getName() {
        return name;
    }

    public PeerClient getClient() {
        return client;
    }
    
    public void displayOwnedChunks() {
        System.out.println("Peer " + name + " owned chunks: " + ownedChunks.keySet());
    }
    
    public void displayDownloadedChunks() {
        System.out.println("Peer " + name + " downloaded chunks: " + downloadedChunks.keySet());
    }
}