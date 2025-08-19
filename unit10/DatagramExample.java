import java.io.UnsupportedEncodingException;
import java.net.*;

public class DatagramExample {
    public static void main(String[] args) {
        String s = "This is a text.";

        try {
            byte[] data = s.getBytes("UTF-8");
            InetAddress ia = InetAddress.getByName("www.ibibliow.org");
            int port = 7;

            DatagramPacket dp = new DatagramPacket(data, data.length, ia, port);
            System.out.println("This packet is addressed to " + dp.getAddress() + " on port " + dp.getPort());
            System.out.println("There are " + dp.getLength() + "Bytes of data in the packet");

            // correctly converts only the actual data from the socket.
            System.out.println(new String(dp.getData(), dp.getOffset(), dp.getLength(), "UTF-8"));

        } catch (UnknownHostException | UnsupportedEncodingException ex) {
            System.err.println(ex);
        }
    }

}
// create a jsp file to display a button and a textarea. whenw the button is
// clicked,show the paragraph typed by user with counts of word and white-space.

// datagram packet-> setter method: -> alllow updating or changing in existing packet instead of creating a new one.
// method:
// 1.setdata(byte[]data)
// consturctor in datagram socketclass.
// datagramSocket()
// datagramsocket(int port)
// datagramsocket(socketAddress address)