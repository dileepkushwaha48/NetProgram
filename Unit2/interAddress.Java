import java.net.*;

public class InetAddressExample{
    public static void main(String[]0 args){
        try{
            InetAdress address = InetAdress.getByName(host:"www.google.com");
            // InetAddress address = InetAddress.getLocalHost()
            System.out.println(address);
            // System.out.println("Hostname:"+ address.getHostName());
            System.out.println("IP address:" + address.getHostAdress());
            System.out.println("Canonical hostname:", + address);
            System.out.println(address);
        }catch(Exception e){
            // todo: handle exception.
            System.out.println("An error occures");
        }
    }
}