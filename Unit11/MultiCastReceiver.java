import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.util.Enumeration;

public class MultiCastReceiver {

    public static void main(String[] args) throws IOException {
        String groupAddress = "224.0.0.1";
        int port = 8888;

        InetAddress group = InetAddress.getByName(groupAddress);

        MulticastSocket socket = new MulticastSocket(port);
        socket.setReuseAddress(true); // Optional but recommended

        // List all interfaces.
        Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();

        while (interfaces.hasMoreElements()) {
            NetworkInterface niEnum = interfaces.nextElement();
            System.out.println("Found interface: " + niEnum.getName());
        }

        // Pick a specific interface (change "wlan0" if needed)
        NetworkInterface ni = NetworkInterface.getByName("wlan0");
        if (ni == null) {
            System.out.println("Interface wlan0 not found.");
            return;
        }

        // Fixed: Use InetSocketAddress for joinGroup
        socket.joinGroup(new InetSocketAddress(group, port), ni);

        System.out.println("Joined group. Waiting for multicast message...");

        byte[] buffer = new byte[256];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);

        String message = new String(packet.getData(), 0, packet.getLength());
        System.out.println("Received: " + message);

        socket.leaveGroup(new InetSocketAddress(group, port), ni);
        socket.close();
    }
}
