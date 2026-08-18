package guiExamples;

import javax.swing.SwingUtilities;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
public class GridLayoutExample {
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createGUI();
			}
		});
	}
	
	
	public static void createGUI() {
		JFrame frame = new JFrame("GridLayout Example");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		JPanel panel = new JPanel(new GridLayout(0, 4));
		for (int i = 1; i <= 14; i++) {
			JButton button = new JButton("Button " + i);
			panel.add(button);
		}
		
		frame.add(panel);
		frame.pack(); // set top-level window to “right” size
		
		frame.setVisible(true);
	}
}