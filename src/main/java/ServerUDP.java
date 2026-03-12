import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ServerUDP {
    private int porta;
    private byte[] buffer = new byte[1024];
    private DatagramSocket socket;
    private DatagramPacket packet;
    private InetAddress responseAddress;
    private int responsePort;

    public ServerUDP(int porta) {
        this.porta = porta;
        socket = null;
        packet = null;
    }

    public void avvia() throws IOException{
        socket = new DatagramSocket(porta);
    }

    public String ricevi() throws IOException{
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);

        responseAddress = packet.getAddress();
        responsePort = packet.getPort();

        String msg = new String(packet.getData(), 0, packet.getLength());
        System.out.println("CLIENT DICE: " + msg);
        return msg;
    }

    public void manda(String msg) throws IOException {
        buffer = msg.getBytes();

        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, responseAddress, responsePort);
        socket.send(packet);
    }

    public void termina(){
        socket.close();
    }
}
