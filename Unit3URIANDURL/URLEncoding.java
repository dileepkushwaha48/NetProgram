
import java.net.*;
import java.nio.charset.StandardCharsets;



public class URLEncoding {
    public static void main(String[] args) {
        try{
            // String filename = "report #1.pdf";
            String filename = "Hello world ! I am fit & Healthy";
            // String encodedFilename = URLEncoder.encode(filename,StandardCharsets.UTF_8);
            String encodedFilename = URLEncoder.encode(filename,StandardCharsets.UTF_8);

            

            System.out.println("OriginaL Filename: " + filename);
            System.out.println("Encoded Filename:" + encodedFilename);

        }catch(Exception e){
           System.out.println("An error occured: " + e.getMessage());
        }

        
    }
    
}
