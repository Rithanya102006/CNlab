package ex6;

import java.io.*;
import java.net.*;

public class Serverarp {
    public static void main(String[] args) {
        int port = 5604;
        String[] ip = { "165.165.80.80", "165.165.79.1" };
        String[] mac = { "6A:08:AA:C2", "8A:BC:E3:FA" };

        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("ARP Server listening on port " + port);

            while (true) {
                try (Socket client = server.accept();
                     BufferedReader din = new BufferedReader(
                         new InputStreamReader(client.getInputStream()));
                     DataOutputStream dout = new DataOutputStream(client.getOutputStream())) {

                    System.out.println("Client connected: " + client.getRemoteSocketAddress());

                    String requestIP = din.readLine();
                    System.out.println("Received IP: " + requestIP);

                    String responseMAC = null;
                    for (int i = 0; i < ip.length; i++) {
                        if (requestIP.equals(ip[i])) {
                            responseMAC = mac[i];
                            break;
                        }
                    }

                    if (responseMAC != null) {
                        dout.writeBytes(responseMAC + "\n");
                        System.out.println("Sent MAC: " + responseMAC);
                    } else {
                        dout.writeBytes("NOT_FOUND\n");
                        System.out.println("Sent NOT_FOUND");
                    }
                } catch (IOException ex) {
                    System.err.println("Error handling client: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        } catch (IOException ex) {
            System.err.println("Server error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
