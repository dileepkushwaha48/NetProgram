import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class DictClient {
    public static void main(String[] args) {
        String server = "dict.org";
        int port = 2628;

        try (Socket socket = new Socket(server, port)) {
            socket.setSoTimeout(30000);

            // output and input stream
            Writer writer = new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8);
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));

            // read and validate server response
            String serverResponse = reader.readLine();
            if (!serverResponse.startsWith("200")) {
                System.err.println("error: unexpected response from server: " + serverResponse);
                return;
            }

            // request availabe databases
            writer.write("SHOW DB\r\n");
            writer.flush();

            System.out.println("Avilable databases: ");
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals(".")) {
                    break;
                }
                System.out.println(line);
            }

            // word to define
            String word = "gold";

            // send request to define the word
            writer.write("DEFINE fd-eng-lat " + word + "\r\n");
            writer.flush();

            // read and print response
            boolean definitionFound = false;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("552")) {
                    System.out.println("No definition found for: " + word);
                    break;
                }
                if (line.equals(".")) {
                    break;
                }
                if (!line.matches("^\\d{3} .*")) {
                    definitionFound = true;
                    System.out.println(line);
                }
            }

            if (!definitionFound) {
                System.out.println("No valid definition returned.");
            }

            // close connection
            writer.write("quit\r\n");
            writer.flush();
        } catch (SocketTimeoutException e) {
            // TODO: handle exception
            System.out.println("Error: server tool too long to repond. try again later.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}