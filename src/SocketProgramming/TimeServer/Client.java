package SocketProgramming.TimeServer;

import java.io.*;
import java.util.*;
import java.net.*;

public class Client {

    public static void main(String args[]) {
        try {
            DatagramSocket ds = new DatagramSocket();

            DatagramPacket dreceive, dsend;
            byte b1[], b2[];

            // Create a request message
            String msg = "Time Request";
            b1 = msg.getBytes();

            // Create a packet to send to the server
            InetAddress serverAddress = InetAddress.getByName("localhost");

            dsend = new DatagramPacket(
                    b1, b1.length, serverAddress, 5000
            );

            // Send the request
            ds.send(dsend);

            // Receive the time from the server
            b2 = new byte[1024];

            dreceive = new DatagramPacket(b2, b2.length);

            ds.receive(dreceive);

            // Convert received bytes into a string
            String time = new String(
                    dreceive.getData(), 0, dreceive.getLength()
            );

            System.out.println("Time from Server: " + time);

            // Close the socket
            ds.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

