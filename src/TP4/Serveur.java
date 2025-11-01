package TP4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.util.HashSet;
import java.util.Set;

public class Serveur {

    public static void main(String[] args) {

        Set<InetSocketAddress> clients = new HashSet<>();

        try (DatagramSocket socket = new DatagramSocket(new InetSocketAddress(1234))) {
            System.out.println("Serveur UDP démarré sur le port " + 1234);

            byte[] buffer = new byte[1024];

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                InetSocketAddress senderAddress = new InetSocketAddress(packet.getAddress(), packet.getPort());

                // Ajouter le client à la liste s’il n’y est pas déjà
                clients.add(senderAddress);

                System.out.println("Message reçu de " + senderAddress + " -> " + message);

                // Diffuser le message à tous les autres clients
                for (InetSocketAddress client : clients) {
                    if (!client.equals(senderAddress)) {
                        byte[] msgData = message.getBytes();
                        DatagramPacket outPacket = new DatagramPacket(msgData, msgData.length, client);
                        socket.send(outPacket);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
