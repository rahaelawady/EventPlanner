package thevenue.network;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost", 5000);

            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            writer.println("Hello Server!");

            System.out.println("Connected to server");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}