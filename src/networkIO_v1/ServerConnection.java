package networkIO_v1;

import java.net.Socket;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class ServerConnection extends Thread {
	private Socket socket;
	
	public ServerConnection(Socket socket) {
		this.socket = socket;
	}

	@Override
	public void run() {
		try (
			PrintWriter pr = new PrintWriter(socket.getOutputStream());
			Scanner socketIn = new Scanner(socket.getInputStream());
			Scanner userInput = new Scanner(System.in);
		) {
			pr.flush();
			pr.println("first message from server");
			pr.flush();
			
			System.out.println(socketIn.nextLine());
			
			while(true) {
				System.out.print(">");
				pr.println(userInput.nextLine());
				pr.flush();
				System.out.println("waiting for client response...");
				String line = socketIn.nextLine();
				System.out.println("client message: " + line);
			}
		}
		catch(IOException e) {
			System.out.println("failed to maintain network IO connection");
		}
	}
}
