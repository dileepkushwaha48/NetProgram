import java.io.IOException;
import java.net.Socket;

public class OOBExample {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("example.com", 8080);


            // enable oobline so urgent data is treated as normal data
            socket.setOOBInline(true);
            System.out.println("OOBIBLINE enabled!");

            // send an urgent byte ((ctrl-c = ascii 3))
            socket.sendUrgentData(3);
            System.out.println("Urgent data sent!");

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
