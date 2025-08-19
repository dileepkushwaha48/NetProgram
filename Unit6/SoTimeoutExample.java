
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.Socket;

public class SoTimeoutExample {
    public static void main(String[] args) {
        try (Socket socket = new Socket("example.com", 80)) {
            // get the current timeout value.
            int currentTimeout = socket.getSoTimeout();
            System.out.println("Current SO_TIMEOUT: " + currentTimeout + "ms");

            // set timeout to 3 mint if not already set.else
            if(currentTimeout == 0){
                socket.setSoTimeout(180000); // 180000 ms = 3mintues.
                System.out.println("SO_TIMEOUT set to 3 minutes.");
            }

            // try to read data with the timeout.
            InputStream in = socket.getInputStream();
            try {
                int data = in.read(); //this waits for data but not longer than so_timeout.
                System.out.println("Data received: " + data);
            } catch (InterruptedIOException e) {
                System.out.println("Read timed out! no data received within the timeout.");
            }
            // socket remains open, so you can try reading again.
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
