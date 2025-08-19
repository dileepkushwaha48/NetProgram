import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class MultiThreadedDaytimeServer {
    private static final int PORT = 43;

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Daytime Server running on port " + PORT);

            while (true) {
                Socket client = server.accept();
                new ClientHandler(client).start(); // Now this works because ClientHandler is static
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    // Make this class static to allow instantiation from static method
    static class ClientHandler extends Thread {
        private final Socket client;

        public ClientHandler(Socket client) {
            this.client = client;
        }

        @Override
        public void run() {
            try (Writer out = new OutputStreamWriter(client.getOutputStream())) {
                out.write(new Date().toString() + "\r\n");
                out.flush();
            } catch (IOException e) {
                System.err.println("Client error: " + e.getMessage());
            } finally {
                try {
                    client.close();
                } catch (IOException ignored) {
                }
            }
        }
    }
}
