import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.io.IOException;
import java.util.Random;
import java.nio.charset.StandardCharsets;

public class QuoteUDPServer {

    public static void main(String[] args) {

        String[] quotes = {
                "People fear, not death, but having life taken from them.",
                "Marvel at perfection, for it is fleeting.",
                "Men's hearts hold shadows darker than any tainted creature.",
                "In War, Victory. In Peace, Vigilance. In Death, Sacrifice.",
                "From wisdom of the world comes wisdom of the self."
        };

        Random random = new Random();

        try (DatagramSocket socket = new DatagramSocket(8080)) {

            System.out.println("Server is listening on port 8080");

            while (true) {

                byte[] buffer = new byte[1024];

                DatagramPacket request = new DatagramPacket(
                        buffer, buffer.length);

                socket.receive(request);

                String message = new String(
                        request.getData(), 0, request.getLength(),
                        StandardCharsets.UTF_8);

                System.out.println("Request received: " + message);

                if (message.equals("exit")) {
                    break;
                }

                if (message.equals("GET")) {

                    String quote = quotes[random.nextInt(quotes.length)];

                    byte[] data = quote.getBytes(StandardCharsets.UTF_8);

                    DatagramPacket response = new DatagramPacket(
                            data, data.length,
                            request.getAddress(), request.getPort());

                    socket.send(response);

                    System.out.println("Quote sent: " + quote);
                }
            }

            System.out.println("Server closed");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}