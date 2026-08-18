package guiMessages;
import java.net.Socket;
import java.util.Scanner;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.*;

public class Client implements ActionListener, Runnable {
	private Socket socket;
	private JTextArea messageDisplay;
	private JTextField messageInput;
	private PrintWriter pw;
	
	public Client() throws IOException {
		SwingUtilities.invokeLater(this::createGUI);

		socket = new Socket(Server.dns, Server.port);
		pw = new PrintWriter(socket.getOutputStream());
	}
	
	private void createGUI() {
		JFrame window = new JFrame("Client view");
		window.setSize(1000, 500);
		window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		messageDisplay = new JTextArea("testing 2");
		window.add(messageDisplay);
		
		messageInput = new JTextField();
		messageInput.addActionListener(this);
		window.add(messageInput, BorderLayout.SOUTH);
		
		window.setVisible(true);
	}
	
	public void run() {
		try (Scanner sc = new Scanner(socket.getInputStream())) {
			while(sc.hasNext()) {
				String data = sc.nextLine();
				messageDisplay.setText(messageDisplay.getText() + "\n" + data);
			}
			
		} catch(IOException e) {
			System.err.println("could not connect to socket input stream");
		}
	}
	
	public void actionPerformed(ActionEvent e) {
		String data = messageInput.getText();
		messageInput.setText("");
		pw.println(data);
		pw.flush();
	}
	
	public static void main(String[] args) {
		try {
			new Thread(new Client()).start();
		} catch(IOException e) {
			System.err.println("failed to initiate client");
		}
	}
}
