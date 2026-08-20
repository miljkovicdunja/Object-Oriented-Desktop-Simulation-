package domaciV1;

import java.awt.Graphics;

public abstract class Figura {
	protected int pol;
	protected int x,y;
	
	public Figura(int x,int y) {
		this.x=x;
		this.y=y;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}
	
	
	public double odrediUdaljenost(Figura f) {
		return Math.sqrt(Math.pow((this.x- f.x),2)+Math.pow((this.y- f.y),2));
	}
	
	public boolean preklapa(Figura f) {
		int x1 = (int)this.getX();
        int y1 = (int)this.getY();
        int x2 = (int)f.getX();
        int y2 = (int)f.getY();
        int distance = (int) Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        return distance <= this.getPoluprecnik();

	}
	public boolean obuhvata(Figura f) {
		int x1 = (int)this.getX();
		int y1 = (int)this.getY();
		int x2 = (int)f.getX();
		int y2 = (int)f.getY();
		int distance = (int) Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
		int tekPoluprecnik=Math.max(this.getPoluprecnik(), f.getPoluprecnik());
		return distance <= tekPoluprecnik;

	}
	
	public abstract int getPoluprecnik();
	public abstract void paint(Graphics g);
	
}
