package ex6;

import java.io.*;
import java.net.*;

public class Clientrarp {
    public static void main(String[] args) {
        String serverHost = "127.0.0.1";
        int serverPort = 1309;

        try (DatagramSocket client = new DatagramSocket();
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {

            InetAddress address = InetAddress.getByName(serverHost);

            System.out.print("Enter the Physical address (MAC): ");
            String mac = console.readLine().trim();

            byte[] sendBuf = mac.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendBuf, sendBuf.length, address, serverPort);
            client.send(sendPacket);
            System.out.println("Sent MAC: " + mac);

            byte[] recvBuf = new byte[1024];
            DatagramPacket recvPacket = new DatagramPacket(recvBuf, recvBuf.length);
            client.receive(recvPacket);

            String ip = new String(recvPacket.getData(), 0, recvPacket.getLength()).trim();
            System.out.println("The Logical Address (IP) is: " + ip);

        } catch (IOException ex) {
            System.err.println("Client error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
