package networkIO_v2;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientHandler extends Thread {
	private Socket socket;
	private Scanner sc;
	private PrintWriter pw;
	public final int id;
	private Transmitter transmitter;
	
	public ClientHandler(Socket socket, int id, Transmitter transmitter) throws IOException {
		this.socket = socket;
		sc = new Scanner(socket.getInputStream());
		pw = new PrintWriter(socket.getOutputStream());
		pw.flush();
		this.id = id;
		this.transmitter = transmitter;
	}

	@Override
	public void run() {
		try {
			while(sc.hasNext()) {
				String data = sc.nextLine();
				transmitter.relayData(data, id);
			}
		} catch(Exception e) {
			
		} finally {
			shutdown();
			transmitter.removeClient(id);
		}
	}
	
	public void send(String data) {
		pw.println(data);
		pw.flush();
	}
	
	public void shutdown() {
		try {
			socket.close();
		} catch (IOException e) {
			System.out.println("socket didn't close normally");
		}
	}
}
