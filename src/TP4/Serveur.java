package TP4;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;

public class Serveur {

    public static void main(String[] args) {
        final int PORT = 1234;

        try {
            InetSocketAddress serverAddress = new InetSocketAddress( PORT);
            DatagramSocket socket = new DatagramSocket(serverAddress);
            System.out.println("Serveur UDP démarré sur le port " + PORT );

            byte[] buffer = new byte[1024];

            while (true) {
                // Préparation du paquet pour la réception
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                // Réception du message
                socket.receive(packet);

                // Extraction du message reçu
                String message = new String(packet.getData(), 0, packet.getLength());
                String clientIP = packet.getAddress().getHostAddress();
                int clientPort = packet.getPort();

                // Affichage du message avec les infos du client
                System.out.println("Message reçu de " + clientIP + ":" + clientPort + " → " + message);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
