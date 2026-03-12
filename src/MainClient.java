import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class MainClient {
    public static void main(String[] args) {
        DatagramSocket dSocket;
        DatagramPacket dPacket;

        int portaServer = 12345;

        try {
            dSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");

            byte[] buffer = new byte[512];
            String messaggioOut = "ciaoo";

            dPacket = new DatagramPacket(messaggioOut.getBytes(), messaggioOut.length(), serverAddress, portaServer);
            dSocket.send(dPacket);

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
