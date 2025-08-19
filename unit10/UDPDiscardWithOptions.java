import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPDiscardWithOptions {
    public static final int SERVER_PORT = 9999;
    public static final String SERVER_ADDRESS = "localhost";

    public static void main(String[] args){
        try(DatagramSocket clientSocket = new DatagramSocket()){

            //set socket options.
            clientSocket.setSoTimeout(5000); // timeout after 5 seconds.
            clientSocket.setSendBufferSize(4096); // 4 kb send buffer.
            clientSocket.setBroadcast(true); // allow broadcasts
            clientSocket.setTrafficClass(0xBB); //Expedited forwarding service

            InetAddress serverAddress = InetAddress.getByName(SERVER_ADDRESS);

            // connect to server (optional for UDP)

            String message = "Hello, UDP Server!";
            byte[] buffer = message.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            clientSocket.send(packet);
            System.out.println("Message sent to " + serverAddress + ":" + SERVER_PORT);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    
}
