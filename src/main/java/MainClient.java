import java.io.IOException;
import java.util.Scanner;

public class MainClient {
    public static void main(String[] args) {
        ClientUDP client = new ClientUDP();
        Scanner scan = new Scanner(System.in);
        int portaServer = 9999;

        try{
            client.avvia();

            String msg;
            do{
                System.out.print("Scrivi il messaggio da mandare: ");
                msg = scan.nextLine();
                client.manda(msg, portaServer);
                if(msg.equalsIgnoreCase("stop"))break;
                client.ricevi();
            } while(!msg.equalsIgnoreCase("stop"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        client.termina();
    }
}
