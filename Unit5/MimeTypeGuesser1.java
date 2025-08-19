
import java.io.IOException;
import java.nio.file.Paths;

public class MimeTypeGuesser1 {
    public static void main(String[] args) {
        String filePath = "pd.pdf";

        // guess Mime type using files.probecontent()
        try{
            Path path = Paths.get(filePath);
            String mimeType = Files.probeContentType(path);
            System.out.println("MIME Type (by file content): " + mimeType);

        }catch(IOException e){
            System.out.println("Error determining MIME type: " + e.getme);

        }
    }
    
}
