import java.net.Socket;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class CalculatorTCPClient {

	public static void main(String[] args) {

		try (Socket socket = new Socket("localhost", 9090); Scanner scanner = new Scanner(System.in)) {

			System.out.println("Connected to server");

			BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

			while (true) {

				System.out.print("Enter an expression: ");
				String expression = scanner.nextLine();

				writer.println(expression);

				if (expression.equals("exit")) {
					break;
				}

				String response = reader.readLine();

				if (response == null) {
					System.out.println("Server disconnected");
					break;
				}

				System.out.println(expression + " = " + response);
			}

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}