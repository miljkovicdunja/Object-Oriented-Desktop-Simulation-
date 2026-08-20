package domaciV1;

import java.awt.Frame;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Simulacija extends Frame {
	
	private Scena scene=new Scena(this);
	private boolean pocetak=true;
	
	private void populateWindow(){
		add(scene);
		scene.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode()==KeyEvent.VK_ESCAPE) {	
					scene.stop();
					dispose();
				}
			}
		});
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {	
				Figura f=new Usisivac(getWidth()/2-15,getHeight()/2-15);
				scene.figure.dodaj(f);
				scene.repaint();
				scene.start();
			}
		});
		scene.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode()==KeyEvent.VK_SPACE) {
					if(scene.radi()) {
						scene.pause(); 
						pocetak=false;
					}
					else {
						scene.resume();
					}
				}
				else if(e.getKeyCode()==KeyEvent.VK_ESCAPE) {
					scene.stop();
					dispose();
				}
			}
			
		});

		
		scene.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int x=e.getX();
				int y=e.getY();
				Figura fig=new Kamencic(x, y);
				scene.figure.dodaj(fig);
				if(scene.figure.getBrElem()>=1 && pocetak==true)scene.resume();
				scene.repaint();
			}
		});
		scene.start();
	}
	
	public Simulacija() {
		setBounds(700,200,500,300);
		setResizable(false);
		setTitle("Simulacija");
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				scene.stop();
				dispose();
			}
		});
		populateWindow();
		setVisible(true);
		scene.requestFocus();
		
	}
	
	public static void main(String[] args) {
		new Simulacija();
	}
}
