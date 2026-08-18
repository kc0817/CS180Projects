package guiMessages;
import java.net.Socket;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class ClientHandler extends Thread {
	public final int id;
	private Socket socket;
	private Server server;
	private PrintWriter pw;
	private Scanner sc;
	
	public ClientHandler(Socket socket, Server server, int id) {
		this.socket = socket;
		this.server = server;
		this.id = id;
		
		try {
			this.pw = new PrintWriter(socket.getOutputStream());
			this.sc = new Scanner(socket.getInputStream());
		} catch(IOException e) {
			System.err.println("client handler initiation failed");
			return;
		}
	}
	
	public void run() {
		while(sc.hasNext()) {
			String data = sc.nextLine();
			server.writeToClients(data, id);
		}
	}
	
	public void writeToClient(String data) {
		pw.println(data);
		pw.flush();
	}
}
