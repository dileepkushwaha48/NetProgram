import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class SoLingerExample {

    public static void main(String[] args) {
        try (Socket socket = new Socket("example.com",80)){
            // check current so_linger setting
            int lingerTime = socket.getSoLinger();
            System.out.println("Current SO_LINGER: " +lingerTime);

            // enables so_linger with a timeout of 5seconds.
            if(lingerTime == -1){
                socket.setSoLinger(true, 5);
                System.out.println("SO_LINGER enabled for 5 seconds");

                // send some data
                OutputStream out = socket.getOutputStream();
                out.write("Hello".getBytes());

                // close the socket (wait up to 5seconds for data to send)
                socket.close();
                System.out.println("Socket closed");
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
