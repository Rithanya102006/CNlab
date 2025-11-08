package ex6;

import java.io.*;
import java.net.*;

public class Serverrarp {
    public static void main(String[] args) {
        int port = 1309;
        String[] ip = { "165.165.80.80", "165.165.79.1" };
        String[] mac = { "6A:08:AA:C2", "8A:BC:E3:FA" };

        try (DatagramSocket server = new DatagramSocket(port)) {
            System.out.println("RARP Server listening on port " + port);

            while (true) {
                byte[] recvBuf = new byte[1024];
                DatagramPacket packet = new DatagramPacket(recvBuf, recvBuf.length);
                server.receive(packet);

                String receivedMAC = new String(packet.getData(), 0, packet.getLength()).trim();
                System.out.println("Received MAC: " + receivedMAC);

                String sendIP = null;
                for (int i = 0; i < mac.length; i++) {
                    if (receivedMAC.equals(mac[i])) {
                        sendIP = ip[i];
                        break;
                    }
                }

                if (sendIP == null) {
                    sendIP = "NOT_FOUND";
                }

                byte[] sendBuf = sendIP.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(
                        sendBuf, sendBuf.length, packet.getAddress(), packet.getPort());
                server.send(sendPacket);
                System.out.println("Sent IP: " + sendIP);
                // Optionally continue for multiple requests; if only one request, you can break.
            }
        } catch (IOException ex) {
            System.err.println("RARP Server error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
