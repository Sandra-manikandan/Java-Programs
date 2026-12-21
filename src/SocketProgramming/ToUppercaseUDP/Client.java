package SocketProgramming.ToUppercaseUDP;
import java.net.*;
import java.util.*;
public class Client {

    public static void main(String[] args) {
        try {
            DatagramSocket ds = new DatagramSocket();
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a sentence: ");
            String data = sc.nextLine();
            byte[] sendData = data.getBytes();
            InetAddress ip = InetAddress.getByName("localhost");
            DatagramPacket dp =
                    new DatagramPacket(
                            sendData,
                            sendData.length,
                            ip,
                            5000);
            ds.send(dp);
            byte[] buffer = new byte[1024];
            DatagramPacket response =
                    new DatagramPacket(
                            buffer, buffer.length);
            ds.receive(response);
            String result =  new String(
                    response.getData(),
                    0,
                    response.getLength());
            System.out.println(result);
            ds.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

