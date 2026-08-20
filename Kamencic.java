package domaciV1;

import java.awt.Color;
import java.awt.Graphics;

public class Kamencic extends Figura {

	
	public Kamencic(int x, int y) {
		super(x, y);
		pol=5;
	}

	@Override
	public void paint(Graphics g) {
		g.setColor(Color.black);
		g.fillOval(x-pol/2, y-pol/2, 2*pol, 2*pol);
	}

	@Override
	public int getPoluprecnik() {
		return pol;
	}

}
