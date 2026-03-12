import java.io.IOException;
import java.util.Scanner;

public class MainServer {
    public static void main(String[] args) {
        ServerUDP server = new ServerUDP(9999);
        Scanner scan = new Scanner(System.in);
        try {
            server.avvia();
            String msg;
            do{
                msg = server.ricevi();
                if(msg.equalsIgnoreCase("stop"))break;
                server.manda(msg);
            } while (!msg.equalsIgnoreCase("stop"));
        } catch (IOException e){
            throw new RuntimeException(e);
        }

        server.termina();
    }
}
