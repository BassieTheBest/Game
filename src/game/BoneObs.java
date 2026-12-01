package game;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class BoneObs extends GameObject{
	private Random random = new Random();
	BufferedImage image;

	public BoneObs() {}
	
	public BoneObs(double x, double y, double speed, double width, double height, Color color) {
		super(x, y, speed, width, height, color);
		loadImage();
	}
	
	public void update() {
		if (this.y+this.height <= 0) {
			this.y = 620;
			this.width = random.nextDouble(175, 500);
			this.x = random.nextDouble(0, 350);
		}
		this.y -= this.speed;
	}
	
	public void render(Graphics g) {
		g.drawImage(image, (int)x, (int) y, (int) width, (int) height, null);
	}
	
	public void loadImage() {
		File imageFile = new File("Images/Platforms.png");
		try {
			this.image = ImageIO.read(imageFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
