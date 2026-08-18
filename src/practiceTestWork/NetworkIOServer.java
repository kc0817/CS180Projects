package practiceTestWork;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;

public class NetworkIOServer implements Runnable {
	public static final int port = 5150;
	public static final String dns = "localhost";
	
	public static void main(String[] args) {
		try (ServerSocket ss = new ServerSocket(port)) {
			System.out.println("port " + port + " successfully allocated to server");
			while(true) {
				Socket socket = ss.accept();
				System.out.println("connected to a client");
				Thread handler = new Thread(new NetworkIOServer(socket));
				handler.start();
			}
			
		} catch(IOException e) {
			System.out.println("failed to allocate port 5150 to server");
		}
	}
	
	private Socket socket;
	
	public NetworkIOServer(Socket socket) {
		this.socket = socket;
	}
	public void run() {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
			oos.flush();
			ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
			
			while(true) {
				String input = (String) ois.readObject();
				
				if(input.equals("QUIT")) {
					System.out.println("closing server side");
					oos.close();
					ois.close();
					socket.close();
					return;
				}
				
				int numWords = input.split(" ").length;
				oos.writeInt(numWords);
				oos.flush();
			}
			
		} catch(IOException e) {
			System.out.println("failed to maintain client connection");
		} catch (ClassNotFoundException e) {
			System.out.println("unexpected object came through the ois");
		}
	}
}
