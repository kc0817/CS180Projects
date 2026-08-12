package networkIO_v2;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Onboarder extends Thread {
	public static final String dns = "localhost";
	public static final int port = 4243;
	public static final int maxClients = 3;
	
	public static void main(String[] args) {
		try (ServerSocket serverSocket = new ServerSocket(port)) {
			System.out.println("port " + port + " successfully allocated to server");
			Transmitter transmitter = new Transmitter();
			
			while(transmitter.numClients() < maxClients) {
				Socket socket = serverSocket.accept();
				transmitter.addClient(socket);
			}
			
		} catch(IOException e) {
			System.out.println("failed to start server socket at port " + port);
		}
	}
}
