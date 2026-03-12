import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClientUDP {
    private DatagramSocket socket;
    private InetAddress serverAddress;
    private byte[] receiveBuffer = new byte[1024]; // Buffer dedicato alla ricezione

    public void avvia() throws IOException {
        socket = new DatagramSocket();
        serverAddress = InetAddress.getByName("localhost");
    }

    public void manda(String msg, int serverPort) throws IOException {
        byte[] sendBuffer = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, serverPort);
        socket.send(packet);
    }

    public String ricevi() throws IOException {
        DatagramPacket packet = new DatagramPacket(receiveBuffer, receiveBuffer.length);
        socket.receive(packet);

        String msg = new String(packet.getData(), 0, packet.getLength());
        System.out.println("SERVER DICE: " + msg);
        return msg;
    }

    public void termina() {
        socket.close();
    }
}