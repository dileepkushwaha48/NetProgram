import java.net.*;


public class int4and6Address {
    // inet4address

    public static void main(String[] args) throws Exception {
        InetAddress  address1 = Inet4Address.getByName("www.google.com");
        System.out.println("IPv4 address: " + address1.getHostAddress());
        System.out.println("Is IPv4 " + (address1 instanceof Inet4Address));


        // inet6address"
        InetAddress address2 = Inet6Address.getByName("ipv6.google.com");
        System.out.println("IPv6 address:" + address2.getHostAddress());
        System.out.println("Is, IPv6: " +(address2 instanceof Inet6Address));
    }


}

// network interface:it provides or establishes connection between hardware/software with the network.
// and consists of IP adress,interfarenance mac address.

// a network interface refresh to the hardware and software components that allow a device to connect a network.

// lab
// write a program in java to extract the inetaddress of the dns ipaddress
// lab format
// theory ,code,output:printand conclusion.


// 

// 2.write a program in java to demonstarate use of different factory method likes getByName,getLocalHost,getHostname,and getaddress.
// 3.write a program in java to demonstarate reachabilitytest.
// 4.write a program in java to resolve the inet4and6Address of google.com.
// nslookup