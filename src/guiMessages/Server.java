package guiMessages;
import java.util.ArrayList;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import javax.swing.*;

public class Server implements ActionListener {
	// network io stuff
	public static final int maxClients = 5;
	public static final int port = 4242;
	public static final String dns = "localhost";
	
	public static int id = 0; // used to determine unique client handler id's
	private final ServerSocket serverSocket;
	private final ArrayList<ClientHandler> ch;
	
	private JTextArea messageDisplay;
	private JTextField messageInput;
	
	public Server() throws IOException {
		serverSocket = new ServerSocket(port);
		ch = new ArrayList<>();

		SwingUtilities.invokeLater(this::createGUI);
	}

	private void createGUI() {
		JFrame window = new JFrame("Server View");
		window.setSize(1000, 500);
		window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		messageDisplay = new JTextArea("testing");
		window.add(messageDisplay);
		
		messageInput = new JTextField();
		messageInput.addActionListener(this);
		window.add(messageInput, BorderLayout.SOUTH);
		
		window.setVisible(true);
	}
	
	private void startClientListening() throws IOException {
		while(ch.size() < maxClients) {
			Socket socket = serverSocket.accept();
			ClientHandler c = new ClientHandler(socket, this, id++);
			c.start();
			ch.add(c);
		}
	}
	
	public synchronized void writeToClients(String data, int id) {
		for(ClientHandler c : ch)
			c.writeToClient(data);
		messageDisplay.setText(messageDisplay.getText() + "\n" + data);
	}
	
	public void actionPerformed(ActionEvent e) {
		writeToClients(messageInput.getText(), -1);
		messageInput.setText("");
	}
	

	public static void main(String[] args) {
		Server server;
		try {
			server = new Server();
		} catch(IOException e) {
			System.err.println("unable to allocate port " + port + " to the server");
			return;
		}
		
		try {
			server.startClientListening();
		} catch(IOException e) {
			System.err.println("client listening failed");
			return;
		}
	}
}
