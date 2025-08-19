import java.net.*;

public class OpenUrlConnection {
    public static void main(String[] args) throws  Exception{
        URI uri = new URI("https://www.example.com");
        URL url = uri.toURL();
        URLConnection connection = url.openConnection();
        System.out.println("Connection opened to: " + url);
        System.out.println(connection);

        connection.setRequestProperty("Accept","text/html");
        connection.setRequestProperty("Accept","JSON/XML");
        System.out.println("Connection-type: " + connection.getHeaderField("Content-type"));
        System.out.println("Connection-length: " + connection.getHeaderField("Content-length"));

    }
    
}
