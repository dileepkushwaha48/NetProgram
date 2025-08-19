import java.net.*;
import java.nio.charset.StandardCharsets;

public class URLDecoderExample {  
    public static void main(String[] args) {
        try {
            String encodedFilename = "report+%231.pdf";
            String decodedFilename = URLDecoder.decode(encodedFilename, StandardCharsets.UTF_8);

            System.out.println("Original Filename: " + encodedFilename);
            System.out.println("Decoded Filename: " + decodedFilename);
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}


//jsonplaceholder: 

