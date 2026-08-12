package networkIO_v2;

import java.net.Socket;
import java.util.Scanner;
import java.io.IOException;
import java.io.PrintWriter;

public class ClientMain {
	
	public static void main(String[] args) {
		
		try (
				Socket socket = new Socket(Onboarder.dns, Onboarder.port);
				Scanner sc = new Scanner(System.in);
				PrintWriter pw = new PrintWriter(socket.getOutputStream());
			) {
			System.out.println("connected to server");
			
			
			Thread reader = new Thread() {
				@Override
				public void run() {
					Scanner sc;
					try {
						sc = new Scanner(socket.getInputStream());
					} catch (IOException e) {
						System.out.println("failed to initiate socket reading");
						return;
					}
					
					while(sc.hasNext()) {
						String serverData = sc.nextLine();
						System.out.println(serverData);
					}
					
					sc.close();
					System.out.println("socket connection interrupted; stopping client program");
					System.exit(0);
				}
			};
			reader.setDaemon(true);
			reader.start();
			

			while(true) {
				System.out.print(">");
				String userInput = sc.nextLine();
				pw.println(userInput);
				pw.flush();
			}
			
			
		} catch(IOException e) {
			System.out.println("failed to connect to server");
		}
	}
}
