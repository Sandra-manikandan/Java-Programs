package SocketProgramming.TimeServer;
import java.io.*;
import java.util.*;
import java.net.*;
public class Server{
    public static void main(String args[]) {
        try {
            DatagramSocket ds = new DatagramSocket(5000);
            DatagramPacket drecieve;
            byte b1[];

            while (true) {
                b1 = new byte[1024];

                drecieve = new DatagramPacket(b1, b1.length);
                ds.receive(drecieve);

                InetAddress clienAddress = drecieve.getAddress();
                int clientport = drecieve.getPort();

                Thread t = new Thread() {

                    public void run() {
                        try {
                            Date date = new Date();
                            String time = date.toString();

                            byte[] b2 = time.getBytes();
                            DatagramPacket dsend = new DatagramPacket(b2, b2.length, clienAddress, clientport);
                            ds.send(dsend);
                        }catch(Exception e){
                            System.out.println("Error" + e);
                        }
                    }
                };

                t.start();
            }
        } catch (Exception e) {
            System.out.println("Error" + e);
        }
    }
}
