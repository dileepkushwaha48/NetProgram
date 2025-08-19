import java.net.URL;
import java.net.URLConnection;
import java.util.Date;

public class IfModifiedSinceExample {
    public static void main(String[] args) {
        try {
            // Create a URL object for the desired web resource
            URL url = new URL("https://www.example.com");
            
            // Open a connection to the URL
            URLConnection connection = url.openConnection();
            
            // Get the last modified date of the resource
            long lastModified = connection.getLastModified();
            if (lastModified == 0) {
                System.out.println("Could not retrieve last modified date.");
                return;
            } else {
                System.out.println("Original Last Modified: " + new Date(lastModified));
            }
            
            // Set ifModifiedSince to a date in the past
            long oneDayBefore = lastModified - (24 * 60 * 60 * 1000); // 1 day before last modified date
            connection.setIfModifiedSince(oneDayBefore);
            
            // Connect to the server
            connection.connect();
            
            // Check if the resource was modified since the specified date
            if (connection.getLastModified() > oneDayBefore) {
                System.out.println("The resource has been modified since the specified date.");
            } else {
                System.out.println("The resource has NOT been modified since the specified date.");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
