package SimAnimal;

import java.awt.FlowLayout;
import java.io.IOException;
import javax.swing.*;

public class Driver {
	
	public static final int WIDTH = 1024;
	public static final int HEIGHT = 768;
	int scale = 1;
	int petX,petY;
	int x,y;

	public static void main(String avg[]) throws IOException {
		new Driver();
	}
	
	public static String petName() {
		String petName;
		JTextField petNameField = new JTextField();
		JPanel messageBox = new JPanel(new FlowLayout());
		messageBox.add(new JLabel("Please name your pet."));
		messageBox.add(petNameField);
		
		
		
		return petName;
	}
	
	public Driver() throws IOException { // TODO: Make this not be test code lmao
		Icon icon = new ImageIcon("src/resources/assets/testgif.gif"); // TODO: this image should be the background for the game, not a random gif from my computer
		JFrame frame = new JFrame("SimAnimal");
		frame.setLayout(new FlowLayout());
		frame.setSize(WIDTH * scale,HEIGHT * scale);
		JLabel label = new JLabel(icon);
		frame.add(label);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	
	public void updateLocation() {
		x += locationUpdate(0,x);
		x += locationUpdate(1,y);
		
		this.petX = petX;
		this.petY = petY;
	}
	
}
