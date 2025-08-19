import java.io.IOException;
import  java.net.*;
import  java.util.Date;


public class CheckIfModified {
    public static void main(String[] args) {
        try {
            URI uri = new URI("https://www.example.com");
            URL url = uri.toURL();

            // open a connection
            URLConnection connection = url.openConnection();

            // set the ifmodifiedsince time to 24 hours ago
            long lastChecked = System.currentTimeMillis() - (24 * 60 * 60* 1000);// 24 hours ago
            connection.setIfModifiedSince((lastChecked));
            
            // get the value set
            System.out.println("If-Modified-Since: " + new Date(connection.getIfModifiedSince()));
            // coonnection to the server.
            connection.connect(); 

            // get the last modified date of the resource
            long lastModified = new Date (connection.getLastModified());
            System.out.println("Last Modified: " + lastModified);

            if(lastModified == 0){
                System.out.println("The server did not provide a last-modified header.");
            }else if(lastModified > lastChecked){
                System.out.println("The resource has been updated since the last check. ");
            }else{
                System.out.println("The resource has not been modified since the last check.");
            }

        } catch (URISyntaxException e) {
            System.err.println("Invalid URI: " + e.getMessage());
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    
}
