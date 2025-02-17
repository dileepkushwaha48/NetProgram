import java.net.*;
public class ReachabilityTest{
    public static void main(String[] args){
        try{
            InetAddress address = InetAddress.getByName("www.youtube.com");
            if(address.isReachable(500)){
                System.out.println("Address is reached");
//:dns:ip address ipv4 and ipv6:it 's provide abstraction'
            }else{
                System.out.println("Cannot be reached");
                
            }

        }catch(Exception e){
            // todo:handle exception.
        }
    }
}