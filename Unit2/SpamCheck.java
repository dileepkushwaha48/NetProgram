import java.net.InetAddress;

public class SpamCheck {
    public static void main(String[] args) {
        String spamServer = "spam.example.com";

        try{
            InetAddress address = InetAddress.getByName(spamServer);
            System.out.println("This might me a spam address:" + address.getHostAddress());
        }catch(Exception e){
            System.out.println("This is not a spam address");
        }
    }
    
}


/* email types
 * good email:this will be going in inbox
 * bad email:this will be going in block/spam folder.
 * what is the source: realperson,suspicious source.
 * weird words: FREE MONEY,clickHere Now
 * Too many links.
 * DNSBL:DNS.based blakhole list
 * Processing webserver logfile:server log file
 * __global counter website.
 * ___counts the total number of visitors.
 */