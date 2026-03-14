import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.*;

public class MainClientMulticastUDP {
    public static void main(String[] args){
        String COLORE_CLIENT = "\033[1;31m";
        String RESET = "\033[0m";

        DatagramSocket dSocket = null;
        MulticastSocket mSocket = null;

        DatagramPacket outPacket = null;
        DatagramPacket inPacket = null;
        byte[] buffer;
        byte[] gBuffer;

        InetAddress serverAddress;
        InetAddress groupAddress;
        int serverPort = 9999;
        int groupPort = 8888;

        String outMessage;
        String inMessage;

        try{
            //1) Invio messaggio
            System.out.println(COLORE_CLIENT + "Client attivo" + RESET);
            dSocket = new DatagramSocket();
            serverAddress = InetAddress.getLocalHost();

            System.out.println(COLORE_CLIENT + "Preparando il messaggio da inviare..."  + RESET);
            outMessage = "Ciao Server!";
            outPacket = new DatagramPacket(outMessage.getBytes(), outMessage.length(), serverAddress, serverPort);
            dSocket.send(outPacket);
            System.out.println(COLORE_CLIENT + "Messaggio inviato al server" + RESET);

            //2) Ricezione
            System.out.println(COLORE_CLIENT + "In attesa della risposta del server..." + RESET);
            buffer = new byte[512];
            inPacket = new DatagramPacket(buffer, buffer.length);
            dSocket.receive(inPacket);
            inMessage = new String(inPacket.getData(), 0, inPacket.getLength());
            System.out.println(COLORE_CLIENT + "Server risponde: " + RESET + inMessage);

            //3) Unione al group multicast
            System.out.println(COLORE_CLIENT + "Entrando nel gruppo..." + RESET);
            mSocket = new MulticastSocket(groupPort);
            groupAddress = InetAddress.getByName("239.255.255.250");
            mSocket.joinGroup(groupAddress);
            System.out.println(COLORE_CLIENT + "Client entrato nel gruppo" + RESET);

            System.out.println(COLORE_CLIENT + "Attendendo messaggi dal gruppo..." + RESET);
            gBuffer = new byte[1024];
            inPacket = new DatagramPacket(gBuffer, gBuffer.length);
            mSocket.receive(inPacket);

            inMessage = new String(inPacket.getData(), 0, inPacket.getLength());
            System.out.println(COLORE_CLIENT + "Gruppo dice: " + RESET + inMessage);

            System.out.println(COLORE_CLIENT + "Uscendo dal gruppo..." + RESET);
            mSocket.leaveGroup(groupAddress);
            System.out.println(COLORE_CLIENT + "Client uscito dal gruppo" + RESET);
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
        finally {
            if(dSocket != null){
                dSocket.close();
            }
            if(mSocket != null){
                mSocket.close();
            }
        }
    }
}
