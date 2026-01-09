package ЛР9;

import java.io.*;
import java.net.*;

public class PeerClient {
    private Peer parentPeer;

    public PeerClient(Peer parentPeer) {
        this.parentPeer = parentPeer;
    }

    public String requestChunk(String targetHost, int targetPort, String chunkId) {
        String response = null;
        try (Socket socket = new Socket(targetHost, targetPort);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println("REQUEST_CHUNK:" + chunkId);

            response = in.readLine();
            System.out.println("Peer " + parentPeer.getName() + " received from " + targetHost + ":" + targetPort + ": " + response);

            if (response != null && response.startsWith("CHUNK_DATA:")) {
                String[] parts = response.split(":");
                parentPeer.storeChunk(parts[1], parts[2]); 
                return parts[2];
            }

        } catch (UnknownHostException e) {
            System.out.println("Peer " + parentPeer.getName() + " target not found: " + targetHost + ":" + targetPort);
        } catch (IOException e) {
            System.out.println("Peer " + parentPeer.getName() + " client error: " + e.getMessage());
        }
        return null;
    }
}