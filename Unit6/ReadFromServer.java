
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

public class ReadFromServer {
    public static void main(String[] args) {
        String somehost = "example.com";
        int someport = 80;

        try {
            // connect to the server.
            Socket socket = new Socket(somehost, someport);

            // set up input (reading) and output (writting) strems.
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintStream pstream = new PrintStream(socket.getOutputStream());

            // send an http get request
            pstream.println("GET / HTTP/1.1");
            pstream.println("Host: " + somehost);
            pstream.println("connection close: "); // close connection after resoponse.

            pstream.println();

            // read and print the server response.
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            // close the socket
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
