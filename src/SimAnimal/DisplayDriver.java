package SimAnimal;

import java.awt.FlowLayout;
import java.io.IOException;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class DisplayDriver {

	public static void main(String avg[]) throws IOException {
		DisplayDriver test = new DisplayDriver();
	}
	
	public DisplayDriver() throws IOException { // TODO: Make this not be test code lmao
		Icon icon = new ImageIcon("src/resources/assets/testgif.gif");
		JFrame frame = new JFrame("Animation");
		frame.setLayout(new FlowLayout());
		frame.setSize(384,256);
		JLabel label = new JLabel(icon);
		frame.add(label);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
}
