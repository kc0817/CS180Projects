package networkIO_v2;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;

public class Transmitter {
	private ArrayList<ClientHandler> clientHandlers;
	
	public Transmitter() {
		clientHandlers = new ArrayList<>();
	}
	
	public synchronized void addClient(Socket socket) throws IOException {
		int id = clientHandlers.size();
		ClientHandler cr = new ClientHandler(socket, id, this);
		clientHandlers.add(cr);
		cr.start();
	}
	
	public synchronized void relayData(String data, int sourceI) {
		System.out.println("relaying data: " + data);
		for(int i = 0; i < clientHandlers.size(); i++) {
			if(i == sourceI)
				continue;
			clientHandlers.get(i).send(data);
		}
	}
	
	public int numClients() {
		return clientHandlers.size();
	}
	
	public synchronized void shutdown() {
		for(ClientHandler c : clientHandlers)
			c.shutdown();
	}
}
