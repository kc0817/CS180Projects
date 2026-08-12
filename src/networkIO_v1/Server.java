package networkIO_v1;

import java.util.ArrayList;
import java.net.Socket;
import java.net.ServerSocket;
import java.io.IOException;

public class Server {
	public static final String dns = "localhost";
	public static final int port = 4243;
	public static final int maxClients = 3;
	
	private ArrayList<ServerConnection> clientConnections;
	
	public Server(int port) throws IOException {
		ServerSocket serverSocket = new ServerSocket(port);
		clientConnections = new ArrayList<>();
		System.out.println("listening for clients");
		while(clientConnections.size() < maxClients) {
			Socket s = serverSocket.accept();
			System.out.println("connected to client");
			ServerConnection c = new ServerConnection(s);
			clientConnections.add(c);
			c.start();
		}
		
		serverSocket.close();
	}
	
	public static void main(String[] args) {
		try {
			new Server(port);
		} catch(IOException e) {
			System.out.println("server failed to start at port " + port);
		}
	}
}
