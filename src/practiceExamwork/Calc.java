package practiceExamwork;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class Calc extends JFrame implements ActionListener {
	JTextField displayJText;
	
	public void display() {
		this.setSize(500, 500);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		displayJText = new JTextField();
		JPanel contentPane = (JPanel) this.getContentPane();
		contentPane.setLayout(new GridLayout(2, 1));
		this.add(displayJText);
		
		JPanel buttons = new JPanel(new GridLayout(4, 3));
		for(int i = 0; i < 10; i++) {
			JButton b = new JButton("" + i);
			b.setActionCommand("" + i);
			b.addActionListener(this);
			buttons.add(b);
		}
		JButton b = new JButton("CL");
		b.setActionCommand("CL");
		b.addActionListener(this);
		buttons.add(b);
			
		this.add(buttons);
		this.setVisible(true);
	}
	
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals("CL"))
			displayJText.setText("");
		else
			displayJText.setText(displayJText.getText() + e.getActionCommand());
	}
	
	public static void main(String[] args) {
		Calc calc = new Calc();
		calc.display();
	}
}
