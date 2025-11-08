package ex6;

import java.io.*;
import java.net.*;

public class Clientarp {
    public static void main(String[] args) {
        String serverHost = "127.0.0.1";
        int serverPort = 5604;

        try (Socket socket = new Socket(serverHost, serverPort);
             BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
             DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
             BufferedReader din = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("ARP Client connected to " + serverHost + ":" + serverPort);

            System.out.print("Enter the Logical address (IP): ");
            String ip = console.readLine();

            dout.writeBytes(ip + "\n");
            String mac = din.readLine();

            System.out.println("The Physical Address (MAC) is: " + mac);

        } catch (IOException ex) {
            System.err.println("Client error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
