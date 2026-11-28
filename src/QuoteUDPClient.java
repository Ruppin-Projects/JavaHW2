import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.io.IOException;
import java.util.Scanner;
import java.nio.charset.StandardCharsets;

public class QuoteUDPClient {

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket();
                Scanner scanner = new Scanner(System.in)) {

            InetAddress address = InetAddress.getByName("localhost");

            while (true) {

                System.out.print("Enter GET or exit: ");
                String message = scanner.nextLine();

                if (!message.equals("GET") && !message.equals("exit")) {
                    System.out.println("Invalid command");
                    continue;
                }

                byte[] data = message.getBytes(StandardCharsets.UTF_8);

                DatagramPacket request = new DatagramPacket(
                        data, data.length, address, 8080);

                socket.send(request);

                if (message.equals("exit")) {
                    break;
                }

                byte[] buffer = new byte[1024];

                DatagramPacket response = new DatagramPacket(
                        buffer, buffer.length);

                socket.receive(response);

                String quote = new String(
                        response.getData(), 0, response.getLength(),
                        StandardCharsets.UTF_8);

                System.out.println("Quote: " + quote);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}