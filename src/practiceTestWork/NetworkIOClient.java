package practiceTestWork;

import java.net.Socket;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.util.Scanner;

public class NetworkIOClient {
	public static void main(String[] args) {
		try(
			Socket socket = new Socket(NetworkIOServer.dns, NetworkIOServer.port);
			Scanner inputSc = new Scanner(System.in);
		) {
			ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
			oos.flush();
			ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
			
			while(true) {
				System.out.println("input string below");
				String input = inputSc.nextLine();
				
				oos.writeObject(input);
				oos.flush();
				
				if(input.equals("QUIT")) {
					System.out.println("closing client side");
					inputSc.close();
					oos.close();
					ois.close();
					socket.close();
					return;
				}
				
				int numWords = ois.readInt();
				System.out.println("num words in your input: " + numWords);
			}
			
			
		} catch(IOException e) {
			System.out.println("failed to connect to " + NetworkIOServer.dns  + " at port " + NetworkIOServer.port);
		}
	}
}
