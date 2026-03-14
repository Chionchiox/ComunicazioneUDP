import java.io.IOException;
import java.net.*;

public class MainServerMulticastUDP {


    public static void main(String[] args) {
        final String COLORE_SERVER = "\u001B[34m";
        final String RESET = "\033[0m";

        int porta = 9999;
        int groupPort = 8888;
        DatagramSocket dSocket = null;
        MulticastSocket mSocket = null;

        DatagramPacket outPacket;
        DatagramPacket inPacket;
        byte[] inBuffer;

        InetAddress groupAddress;

        String outMessage;
        String inMessage;

        try{
            // Inizializziamo il server
            System.out.println(COLORE_SERVER + "Apertura porta del server..." + RESET);
            dSocket = new DatagramSocket(porta);
            System.out.println(COLORE_SERVER + "Porta del server aperta. Server Attivo" + RESET);

            while(true){
                // Riceviamo il pacchetto del client
                System.out.println(COLORE_SERVER + "In attesa di messaggi..." + RESET);
                inBuffer = new byte[512];

                inPacket = new DatagramPacket(inBuffer, inBuffer.length);
                dSocket.receive(inPacket);
                inMessage = new String(inPacket.getData(), 0, inPacket.getLength());
                System.out.println(COLORE_SERVER + "Client dice: " + RESET + inMessage);

                InetAddress clientAddress = inPacket.getAddress();
                int clientPort = inPacket.getPort();

                // Mandiamo un messaggio di risposta
                System.out.println(COLORE_SERVER + "Mandando messaggio di risposta..." + RESET);
                outMessage = "Ho ricevuto capo.";
                outPacket = new DatagramPacket(outMessage.getBytes(), outMessage.length(), clientAddress, clientPort);

                dSocket.send(outPacket);
                System.out.println(COLORE_SERVER + "Messaggio di risposta inviato" + RESET);

                // Parte del gruppo
                System.out.println(COLORE_SERVER + "Cercando un gruppo..." + RESET);
                groupAddress = InetAddress.getByName("239.255.255.250");
                mSocket = new MulticastSocket(groupPort);
                System.out.println(COLORE_SERVER + "Gruppo trovato" + RESET);

                Thread.sleep(1000);
                outMessage = "Ciao a tutti.";
                outPacket = new DatagramPacket(outMessage.getBytes(), outMessage.length(), groupAddress, groupPort);
                mSocket.send(outPacket);
                System.out.println(COLORE_SERVER + "Messaggio di benvenuto spedito a tutti." + RESET);
            }
        } catch (InterruptedException | IOException e) {
            throw new RuntimeException(e);
        } finally{
            if(dSocket != null)
                dSocket.close();
        }
    }

}
