import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;


public class GetRequestExample {

    public static void main(String[] args) {
        try {
            // base url of the server-side program(change this to an actual)

            String baseUrl = "https://jsonplaceholder.typicode.com/posts";

            // query parameters(encode them properly)
            String param1 = URLEncoder.encode("value", "UTF-8");
            String param2 = URLEncoder.encode("value2","UTF-8");

            // construct the full url with query parameters.
            String fullUrl = baseUrl + "?param1=" + param1 + "&param2" + param2;

            //create a url object.
            URI uri = new URI(fullUrl);
            URL url = uri.toURL();

            // OPEN A CONNECTION
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET"); // specify get method.args

            // optional:set request headers
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            // get the response code

            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);
            
            // Read response data.
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while((inputLine = in.readLine()) != null){
                response.append(inputLine);
            }
            in.close();

            // print the response

            System.out.println("Response from server: " + response.toString());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}


// proxy server:-> immediate server between clien and the actual server
// client->proxy->server