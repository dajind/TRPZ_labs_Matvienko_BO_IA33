package ЛР9;

public class P2PDemo {
    public static void main(String[] args) throws InterruptedException {
        

        Peer peer1 = new Peer("P1", 8081, "CHUNK_A", "Data_for_A");
        Peer peer2 = new Peer("P2", 8082, "CHUNK_B", "Data_for_B");

        peer1.start();
        peer2.start();
        
        Thread.sleep(1000); 

        System.out.println("\n--- P2P ???????? ---");
        peer1.displayOwnedChunks(); 
        peer2.displayOwnedChunks(); 
        
        System.out.println("\n--- 1. Peer 1 ???????? CHUNK_B ?? Peer 2 ---");
        
        peer1.getClient().requestChunk("localhost", 8082, "CHUNK_B");
        
        Thread.sleep(100); 
        
        System.out.println("\n--- 2. Peer 2 ???????? CHUNK_A ?? Peer 1 ---");
        
        peer2.getClient().requestChunk("localhost", 8081, "CHUNK_A");
        
        Thread.sleep(100); 
        
        System.out.println("\n--- ?????????? ???????? ---");
        peer1.displayDownloadedChunks(); 
        peer2.displayDownloadedChunks(); 
        
        peer1.stop();
        peer2.stop();
    }
}