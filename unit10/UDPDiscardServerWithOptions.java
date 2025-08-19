import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketTimeoutException;

public class UDPDiscardServerWithOptions {
    public static final int PORT = 9999;

    public static void main(String[] args) {
        try(DatagramSocket serverSocket = new DatagramSocket(PORT)) {
            //set some socket options.

            serverSocket.setSoTimeout(10000); // timeout after 10 seconds
            serverSocket.setReceiveBufferSize(4096); //4kb receive buffer
            serverSocket.setBroadcast(true); //allow broadcasts
            serverSocket.setTrafficClass(0x10); //low delay service

            System.out.println("Server listening on port " + PORT);
            byte[] buffer = new byte[4096];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            while(true){
                try{
                    serverSocket.receive(packet); // wait for packet.
                    String received = new String(packet.getData(),0,packet.getLength());
                    System.out.println("Received: " + received + " form " + packet.getAddress() + ":" + packet.getPort());

                    // discard packet (no replay)
                }catch(SocketTimeoutException e){
                    System.out.println("No packet received within timeout.Server continues listening...");
                    
                    
                }
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    
}
