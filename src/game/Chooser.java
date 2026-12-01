package game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;

public class Chooser extends JPanel implements Runnable, ActionListener {
	private static final long serialVersionUID = 1544878978114485164L;
	public JFrame window;
	public Dimension dim;
	public boolean running;
	public Thread gameLoop;
	public JButton Dino;
	public JButton BoneChute;
	
	public Chooser() {}
	public Chooser(String title, int width, int height) {
		this.window = new JFrame(title);
		this.dim = new Dimension(width,height);
		
		this.window.setPreferredSize(this.dim);
		this.window.setMinimumSize(dim);
		this.window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.window.setLocationRelativeTo(null);
		this.window.setResizable(false);
		
		
		this.setDoubleBuffered(true);
		this.setPreferredSize(dim);
		this.window.add(this);
		this.setBackground(Color.black);
		
		Dino = new JButton("Dino Game");
		Dino.addActionListener(this);
		this.add(Dino);
		BoneChute = new JButton("BoneChute");
		BoneChute.addActionListener(this);
		this.add(BoneChute);
		
		this.window.setVisible(true);
		this.requestFocusInWindow();
		this.start();
	}
	
	public void update() {
		
	}
	
	public void render(Graphics g) {
		
	}
	
	@Override
	public void run() {
		while(running) {
			try {
				Thread.sleep(3);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}	
		}
	}
	
	public void start() {
		this.running=true;
		this.gameLoop =  new Thread(this);
		this.gameLoop.start();
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == Dino) {
			DinoGame game = new DinoGame("Game 2026",800,640);
		}
		if (e.getSource() == BoneChute) {
			BoneChute game = new BoneChute("BoneChute 2026",800,640);
		}
		
	}
	
	public static void main(String[] args) {
		Chooser choose = new Chooser("Cooser 2026",800,640);
		
	}
	
	
}
