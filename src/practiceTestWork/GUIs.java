package practiceTestWork;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;


public class GUIs implements ActionListener {
	public static class CircleDrawing extends JComponent {
		private Color fillColor = Color.black;
		
		@Override
		public void paintComponent(Graphics g) {
			Graphics2D g2 = (Graphics2D) g;
			
			g2.setColor(fillColor);
			g2.fillOval((getWidth())/2 - 50, getHeight()/2 - 50, 100, 100);
		}
		
		public void setColor(Color color) {
			this.fillColor = color;
			repaint();
		}
	}
	public static CircleDrawing circleDrawing = new CircleDrawing();
	
	public static void createGUI() {

		JFrame jf = new JFrame();
		jf.setSize(400, 300);
		jf.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		// bottom panel
		GUIs actionListener = new GUIs();
		JPanel jp = new JPanel(new FlowLayout());
		
		JButton red = new JButton("Red");
		red.setActionCommand("red");
		red.addActionListener(actionListener);
		jp.add(red);
		
		JButton green = new JButton("Green");
		green.setActionCommand("green");
		green.addActionListener(actionListener);
		jp.add(green);
		
		JButton blue = new JButton("Blue");
		blue.setActionCommand("blue");
		blue.addActionListener(actionListener);
		jp.add(blue);
		
		jf.add(jp, BorderLayout.SOUTH);
		
		jf.add(circleDrawing, BorderLayout.CENTER);
		
		jf.setVisible(true);
	}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createGUI();
			}
		});
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getActionCommand().equals("red")) 
			circleDrawing.setColor(Color.red);
		else if(e.getActionCommand().equals("green"))
			circleDrawing.setColor(Color.green);
		else if(e.getActionCommand().equals("blue"))
			circleDrawing.setColor(Color.blue);
		
	}
}
