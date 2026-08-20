package domaciV1;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class Scena extends Canvas {
	private Simulacija simulacija;
	Thread thread;
	SkupFigura figure=new SkupFigura();
	private volatile boolean work;
	private boolean paused;
	public Scena(Simulacija simulacija) {
		this.simulacija=simulacija;
		work=false;
		setBackground(Color.gray);
	}
	public synchronized void resume() { 
		if (!work) {
        work = true;
        thread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (work) {
                    if (!paused) {
                        pomeri();
                        repaint();
                    }
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        thread.start();
    }
	}
 
	public synchronized void stop() {
	 	work = false;
	 	paused=false;
 	}


 	public synchronized void pause() {
     	work = false;
     	paused=false;
     	repaint();
 	}

 	public synchronized void start() {
 		work = false;
 		paused=false;
 	}

 	public boolean radi() {
 		return work;
 	} 	
	public synchronized void pomeri() {
		Figura  us=figure.getTekuca();
		for (Figura figura : figure.figure) {
			if(figura instanceof Usisivac) {
				us=(Usisivac) figura;
			}
		}
		Figura bFigura=us;
		if(figure.getBrElem()>1) {
			double rastojanje=getWidth()+getHeight();
			for(Figura figura:figure.figure) {
				if(figura instanceof Kamencic) {
					if(figura.odrediUdaljenost(us)<rastojanje) {
						rastojanje=figura.odrediUdaljenost(us);
						bFigura=figura;
					}
				}
			}
		}
		
		
		if(us.getX()<bFigura.getX()) {
			us.setX((us.getX()+us.getPoluprecnik()/2<bFigura.getX())?us.getX()+us.getPoluprecnik()/2:bFigura.getX());
		}
		if(us.getX()>bFigura.getX()) {
			us.setX((us.getX()-us.getPoluprecnik()/2>bFigura.getX())?us.getX()-us.getPoluprecnik()/2:bFigura.getX());
		}
		if(us.getX()==bFigura.getX()) {
			if(us.getY()>bFigura.getY())us.setY((us.getY()-us.getPoluprecnik()/2>bFigura.getY())?us.getY()-us.getPoluprecnik()/2:bFigura.getY());
			if(us.getY()<bFigura.getY())us.setY((us.getY()+us.getPoluprecnik()/2<bFigura.getY())?us.getY()+us.getPoluprecnik()/2:bFigura.getY());
		}
		if(us.preklapa(bFigura)) {
			if(figure.getBrElem()>1) {
				figure.izbaci(bFigura);
			}
		}
		repaint();
	}
	
	@Override
	public void paint(Graphics g) {
		for(Figura figura:figure.figure) {
			if(!(figura.getX()+figura.getPoluprecnik()/2>getWidth()) && !(figura.getX()-figura.getPoluprecnik()/2<0)
					&&!(figura.getY()+figura.getPoluprecnik()/2>getHeight()) && !(figura.getY()-figura.getPoluprecnik()/2<0)) figura.paint(g);
		}
	}
}
