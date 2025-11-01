package TP4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in);
             DatagramSocket socket = new DatagramSocket()) {

            System.out.print("Entrez votre nom d'utilisateur : ");
            String username = scanner.nextLine();

            InetAddress serverAddress = InetAddress.getByName("127.0.0.1");

            // Thread pour recevoir les messages
            Thread receiveThread = new Thread(() -> {
                byte[] buffer = new byte[1024];
                try {
                    while (true) {
                        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                        socket.receive(packet);
                        String received = new String(packet.getData(), 0, packet.getLength());
                        System.out.println("\n" + received);
                        System.out.print("> ");
                    }
                } catch (Exception e) {
                    System.out.println("Fin de la réception.");
                }
            });

            receiveThread.start();

            System.out.println("Vous pouvez maintenant envoyer des messages (tapez '0' pour quitter)");

            // Boucle d’envoi des messages
            while (true) {
                System.out.print("> ");
                String message = scanner.nextLine();

                if (message.equalsIgnoreCase("0")) {
                    System.out.println("Fermeture du client...");
                    socket.close();
                    break;
                }

                String fullMessage = "[" + username + "] : " + message;
                byte[] buffer = fullMessage.getBytes();
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, serverAddress, 1234);
                socket.send(packet);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
