package TP4;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Client{

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in);
             DatagramSocket socket = new DatagramSocket()) {

            System.out.print("Entrez votre nom d'utilisateur : ");
            String username = scanner.nextLine();

            System.out.println("Vous pouvez maintenant envoyer des messages (tapez '0' pour quitter)");

            while (true) {
                System.out.print("> ");
                String message = scanner.nextLine();

                if (message.equalsIgnoreCase("0")) {
                    System.out.println("Fermeture du client...");
                    break;
                }

                // Préfixer le message avec le nom d'utilisateur
                String fullMessage = "[" + username + "] : " + message;

                // Conversion en tableau de bytes
                byte[] buffer = fullMessage.getBytes();

                // Préparation du paquet à envoyer
                InetAddress serverAddress = InetAddress.getByName("127.0.0.1");
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, serverAddress, 1234);

                // Envoi du message au serveur
                socket.send(packet);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
