package networkIO;
import java.net.Socket;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.IOException;

//public class ClientConnection {
//	// this assumes that a server has already been started
//	public static void main(String[] args) {
//		try (
//			Socket socket = new Socket(Server.dns, Server.port);
//			PrintWriter pr = new PrintWriter(socket.getOutputStream());
//			Scanner socketIn = new Scanner(socket.getInputStream());
//			Scanner userInput = new Scanner(System.in);
//		) {
//			pr.flush();
//			System.out.println("connected to server");
//			
//			pr.println("first message from client");
//			pr.flush();
//			
//			System.out.println(socketIn.nextLine());
//			
//			while(true) {
//				System.out.print(">");
//				pr.println(userInput.nextLine());
//				pr.flush();
//				System.out.println("waiting for server response...");
//				System.out.println(socketIn.nextLine());
//			}
//		} catch(IOException e) {
//			System.out.println("could not establish connection with server " + Server.dns + " at port " + Server.port);
//		}
//	}
//}


public class ClientConnection {
	// this assumes that a server has already been started
	public static void main(String[] args) {
		try (
			Socket socket = new Socket(Server.dns, Server.port);
			PrintWriter pr = new PrintWriter(socket.getOutputStream());
			Scanner socketIn = new Scanner(socket.getInputStream());
			Scanner userInput = new Scanner(System.in);
		) {
			pr.flush();
			System.out.println("connected to server");
			System.out.println(socketIn.nextLine());
			while(true) {
				System.out.print(">");
				pr.println(userInput.nextLine());
				pr.flush();
				System.out.println("waiting for server response...");
				System.out.println(socketIn.nextLine());
			}
		} catch(IOException e) {
			System.out.println("could not establish connection with server " + Server.dns + " at port " + Server.port);
		}
	}
}
