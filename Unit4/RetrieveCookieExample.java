import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List; // Added missing import

public class RetrieveCookieExample {

    public static void main(String[] args) throws Exception {
        
        // Set up a CookieManager to handle cookies
        CookieManager cookieManager = new CookieManager();
        CookieHandler.setDefault(cookieManager);

        // Set a request to a website that sets cookies
        URI uri = new URI("https://httpbin.org/cookies/set?user=JohnDoe&session=abc123");
        URL url = uri.toURL();
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.getResponseCode(); // Trigger the request

        // Retrieve stored cookies
        CookieStore cookieStore = cookieManager.getCookieStore(); // Fixed variable name
        List<HttpCookie> cookies = cookieStore.getCookies();

        // Display cookies
        System.out.println("Stored Cookies:");
        if (cookies.isEmpty()) {
            System.out.println("No cookies stored.");
        } else {
            for (HttpCookie cookie : cookies) {
                System.out.println("Name: " + cookie.getName());
                System.out.println("Value: " + cookie.getValue());
                System.out.println("Domain: " + cookie.getDomain());
                System.out.println("Path: " + cookie.getPath());
                System.out.println("Max Age: " + cookie.getMaxAge());
                System.out.println("Secure: " + cookie.getSecure());
                System.out.println("----------------------");
            }
        }
    }
}
