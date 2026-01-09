package ЛР9;

import java.io.*;
import java.net.*;

public class PeerServer implements Runnable {
    private int port;
    private Peer parentPeer;

    public PeerServer(int port, Peer parentPeer) {
        this.port = port;
        this.parentPeer = parentPeer;
    }

    @Override
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Peer " + parentPeer.getName() + " listening on port " + port);

            while (!Thread.currentThread().isInterrupted()) {
                try (Socket clientSocket = serverSocket.accept();
                     PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

                    String request = in.readLine();
                    if (request != null && request.startsWith("REQUEST_CHUNK:")) {
                        String[] parts = request.split(":");
                        String chunkId = parts[1];
                        
                        String data = parentPeer.getChunk(chunkId); 

                        if (data != null) {
                            out.println("CHUNK_DATA:" + chunkId + ":" + data);
                            System.out.println("Peer " + parentPeer.getName() + " served chunk " + chunkId + " to " + clientSocket.getInetAddress().getHostAddress());
                        } else {
                            out.println("ERROR:CHUNK_NOT_FOUND");
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Peer " + parentPeer.getName() + " server error: " + e.getMessage());
                    break; 
                }
            }
        } catch (IOException e) {
            System.out.println("Peer " + parentPeer.getName() + " failed to start server on port " + port + ": " + e.getMessage());
        }
    }
}