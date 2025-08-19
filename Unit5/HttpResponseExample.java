 import java.io.*;
 import java.net.*;
 
public class HttpResponseExample {
    public static void main(String[] args) {
        
        try{
            URI uri = new URI("https://www.example.com");
            URL url = uri.toURL();

            // open a connection to the url.
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // set the request method(GET by default)
            connection.setRequestMethod("GET");

            // get the response message.
            int responseCode = connection.getResponseCode();

            String responseMessage = connection.getResponseMessage();

            // print out the response code and message
            System.out.println("Response Code: " + responseCode);
            System.out.println("Response Message: " + responseMessage);
            // close the connction.
            connection.disconnect();

        }catch(URISyntaxException e){
            System.err.println("Invalid URI: " + e.getMessage());

            
        }catch(IOException e){
            // handle exception if the url connection fails
            e.printStackTrace();
        }
    }
    
}
