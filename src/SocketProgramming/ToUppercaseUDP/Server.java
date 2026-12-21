package SocketProgramming.ToUppercaseUDP;
import java.net.*;
public class Server {
    public static void main(String[] args) {
        try {
            DatagramSocket ds = new DatagramSocket(5000);
            byte[] buffer = new byte[1024];
            DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
            System.out.println("Server Started...");
            System.out.println("Waiting for client...");
            ds.receive(dp);
            String data = new String(dp.getData(), 0, dp.getLength());
            String result = data.toUpperCase();
            byte[] sendData = result.getBytes();
            DatagramPacket response =  new DatagramPacket( sendData, sendData.length,dp.getAddress(),dp.getPort());
            ds.send(response);
            ds.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
