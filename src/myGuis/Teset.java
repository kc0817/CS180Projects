package myGuis;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class Teset {
	public static void main(String[] args) {
		JOptionPane.showMessageDialog(null, "This is the message", "This is the title", JOptionPane.INFORMATION_MESSAGE);
		
		class OneShot implements ActionListener {
			public void actionPerformed(ActionEvent ae) {
				System.out.printf("Button pressed: %s\n", ae.getActionCommand());
		 	}
		}
	}
}
