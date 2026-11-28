import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.PrintWriter;

public class CalculatorTCPServer {

	public static void main(String[] args) {

		try (ServerSocket serverSocket = new ServerSocket(9090)) {

			System.out.println("Server is listening on port 9090");

			while (true) {

				try (Socket socket = serverSocket.accept()) {

					System.out.println("Client connected");

					BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

					PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

					Double ans = null;

					while (true) {

						String expression = reader.readLine();

						if (expression == null || expression.equals("exit")) {
							break;
						}

						System.out.println(expression);

						String[] parts = expression.split(" ", -1);

						if (parts.length != 3) {
							writer.println("Error: Invalid expression");
							continue;
						}

						double num1;
						double num2;
						String operator = parts[1];

						if (!operator.equals("+") && !operator.equals("-") && !operator.equals("*")
								&& !operator.equals("/")) {
							writer.println("Error: Invalid expression");
							continue;
						}

						try {

							if (ans == null && (parts[0].equals("ANS") || parts[2].equals("ANS"))) {

								writer.println("Error: No previous result");
								continue;
							}

							if (parts[0].equals("ANS")) {
								num1 = ans;
							} else {
								num1 = Double.parseDouble(parts[0]);
							}

							if (parts[2].equals("ANS")) {
								num2 = ans;
							} else {
								num2 = Double.parseDouble(parts[2]);
							}

							if (!Double.isFinite(num1) || !Double.isFinite(num2)) {
								writer.println("Error: Invalid expression");
								continue;
							}

						} catch (NumberFormatException e) {
							writer.println("Error: Invalid expression");
							continue;
						}

						double result = 0;
						String error = null;

						switch (operator) {

						case "+":
							result = num1 + num2;
							break;

						case "-":
							result = num1 - num2;
							break;

						case "*":
							result = num1 * num2;
							break;

						case "/":
							if (num2 == 0) {
								error = "Error: Division by zero";
							} else {
								result = num1 / num2;
							}
							break;

						default:
							error = "Error: Invalid expression";
							break;
						}

						if (error != null) {
							writer.println(error);
						} else if (!Double.isFinite(result)) {
							writer.println("Error: Invalid expression");
						} else {
							ans = result;
							writer.println(result);
						}
					}

				} catch (IOException e) {
					System.out.println(e.getMessage());
				}

				System.out.println("Client disconnected");
			}

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}