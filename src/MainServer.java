import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class MainServer {
    public static void main(String[] args) {
        int porta = 12345;
        DatagramSocket dSocket;
        DatagramPacket packet;

        try {
            dSocket = new DatagramSocket(porta);

            byte[] buffer = new byte[512];

            packet = new DatagramPacket(buffer, buffer.length);
            dSocket.receive(packet);

            String msg = new String(packet.getData(), 0, packet.getLength());
            System.out.println(msg);

        } catch (IOException e){
            e.printStackTrace();
        }
    }
}