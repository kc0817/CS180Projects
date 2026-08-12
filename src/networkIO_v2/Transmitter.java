package networkIO_v2;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;

public class Transmitter {
	private static int numTotalClients = 0;
	private ArrayList<ClientHandler> clientHandlers;
	
	public Transmitter() {
		clientHandlers = new ArrayList<>();
	}
	
	public synchronized void addClient(Socket socket) throws IOException {
		int id = numTotalClients++;
		ClientHandler cr = new ClientHandler(socket, id, this);
		clientHandlers.add(cr);
		cr.start();
		System.out.println("adding client; num clients = " + clientHandlers.size());
	}
	public synchronized void removeClient(int id) {
		for(int i = 0; i < clientHandlers.size(); i++)
			if(clientHandlers.get(i).id == id) {
				clientHandlers.remove(i);
				System.out.println("removing client; num clients = " + clientHandlers.size());
				return;
			}
		System.out.println("remove unsuccessful; no clients with id = " + id);
	}
	
	public synchronized void relayData(String data, int sourceId) {
		System.out.println("relaying data: " + data);
		for(int i = 0; i < clientHandlers.size(); i++) {
			if(clientHandlers.get(i).id == sourceId)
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
