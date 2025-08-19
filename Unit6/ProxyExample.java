import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;

public class ProxyExample {
    public static void main(String[] args) {
        try {
            // define a socks proxy server (ip or hostname and port)
            SocketAddress proxAddress = new InetSocketAddress("myproxy.example.com", 1080);
            Proxy proxy = new Proxy(Proxy.Type.SOCKS, proxAddress);

            // create a socket that connects via this proxy.
            Socket socket = new Socket(proxy);

            // connect to the destination server (e.g., SMTP server on port 25)
            SocketAddress remoteAddress = new InetSocketAddress("login.ibiblio.org", 25);

            socket.connect(remoteAddress);

            System.out.println("Connected via proxy!");
            socket.close();
        } catch (Exception e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
    }
}
