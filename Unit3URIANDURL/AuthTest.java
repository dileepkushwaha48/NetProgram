import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

public class AuthTest {
    public static void main(String[] args) {
        try {
            // set the custom authenticator
            Authenticator.setDefault(new MyAuthenticator());

            // access a password-protected URL
            URI uri = new URI("https://httpbin.org/basic-auth/user/passwd");
            URL url = uri.toURL();
            HttpURLConnection connection = (HttpsURLConnection) url.openConnection();
            //  send request and get response.

            int responseCode = connection.getResponseCode();
            System.out.println("Response code:" + responseCode);


            
        } catch (Exception e) {
             e.printStackTrace();
        }
    }
    
}
