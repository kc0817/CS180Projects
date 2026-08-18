package guiExamples;
import javax.swing.SwingUtilities;
import javax.swing.JComponent;
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
public class View extends JComponent {
	Model model;
	
	View(Model model) {
		this.model = model;
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createGUI();
			}
		});
	}
	
	
	public void createGUI() {
		JFrame frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setSize(640, 480);
		frame.add(this);
		repaint();
		frame.setVisible(true);
	}
	public void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		int x = model.getX();
		int y = model.getY();
		int width = model.getWidth();
		int height = model.getHeight();
		
		g2.setColor(Color.RED);
		g2.fillOval(x, y, width + (int)(Math.random() * 50), height);
	}
	
	public static void main(String[] args) {
		View view = new View(new Model());
	}
}