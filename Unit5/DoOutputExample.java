import java.io.*;
import java.net.*;

public class DoOutputExample {
    public static void main(String[] args) {
        try {
            URI uri = new URI("https://www.example.com/submit");
            URL url = uri.toURL();
            // open a connection to the url.args

            URLConnection uc = url.openConnection();

            // check if output is allowed if not enable it.
            if(!uc.getDoOutput()){
                uc.setDoOutput(true);
            }

            // send data to the server using outputstream
            OutputStream outputStream = uc.getOutputStream();
            PrintWriter writer = new PrintWriter(new OutputStreamWriter(outputStream, "UTF-8"));

            // WRITINFG DATA.
            writer.println("message=HelloServer&name=User123");
            writer.flush(); //ensure data is sent

            // close the writer
            writer.close();
            System.out.println("Data sent successfully!");


        } catch (URISyntaxException e) {
            System.err.println("Invalid URI:" + e.getMessage());
        }catch(IOException ex){
            System.err.println("Error: " + ex.getMessage());
        }
    }
}
