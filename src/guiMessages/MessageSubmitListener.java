package guiMessages;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Scanner;
import java.io.PrintWriter;

public class MessageSubmitListener implements ActionListener {
	public static final HashMap<String, PrintWriter> pwHash = new HashMap<>();
	public static final HashMap<String, Scanner> scHash = new HashMap<>();
	
	
	
	public void actionPerformed(ActionEvent e) {
		// need to send this to all of the other client handlers
	}
}
