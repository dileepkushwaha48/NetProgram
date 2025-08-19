import java.net.URI;
import java.net.URL;

public class SplittingUrl {

    public static void main(String[] args)throws Exception {

        URI uri = new URI("https://username:password@example.com:8080/blog/article.html?id=3");
        URL url = uri.toURL();
        System.out.println("Authority:"+url.getAuthority());
        System.out.println("File:"+url.getFile());6
        System.out.println("User Information:"+url.getUserInfo());
    }
    
}

/*
 * Authority: Domain + Port + UserInfo
 */
