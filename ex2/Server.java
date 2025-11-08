package ex2;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Server {
    public static void main(String[] args) {
        final int port = 4015;

        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);
            while (true) {
                try (Socket socket = server.accept()) {
                    System.out.println("Client connected from " + socket.getRemoteSocketAddress());

                    InputStream in = socket.getInputStream();
                    DataInputStream dis = new DataInputStream(in);

                    int len = dis.readInt();
                    System.out.println("Image Size: " + (len / 1024) + " KB");

                    byte[] data = new byte[len];
                    dis.readFully(data);

                    // Convert bytes to image
                    InputStream ian = new ByteArrayInputStream(data);
                    BufferedImage bImage = ImageIO.read(ian);
                    if (bImage == null) {
                        System.err.println("Received data is not a valid image.");
                        continue;
                    }

                    // Show image in Swing on Event Dispatch Thread
                    SwingUtilities.invokeLater(() -> {
                        JFrame f = new JFrame("Server - Received Image");
                        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                        ImageIcon icon = new ImageIcon(bImage);
                        JLabel l = new JLabel(icon);
                        f.getContentPane().add(l);

                        f.pack();
                        f.setLocationRelativeTo(null);
                        f.setVisible(true);
                    });

                } catch (Exception e) {
                    System.err.println("Error handling client connection: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
