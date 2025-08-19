import java.rmi.*;
import java.rmi.registry.*;

public class MyServer {
    public static void main(String[] args) {
        try {
            Adder stub = new AdderRemote();
            // Bind the remote object with a name
            Naming.rebind("rmi://localhost:5000/adder", stub);
            System.out.println("Server is ready");
        } catch (Exception e) {
            System.out.println("Server exception: " + e);
        }
    }
}