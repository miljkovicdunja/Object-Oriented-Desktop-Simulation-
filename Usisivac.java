package domaciV1;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

public class Usisivac extends Figura {
	int pomeriUsisivac= pol/2;;

	public Usisivac(int x, int y) {
		super(x, y);
		pol=15;
	}

	@Override
	public void paint(Graphics g) {	
		int greska=(int)Math.sqrt(pol*pol-(45/2-pol)*(45/2-pol));
		int xTacke[]= {x-greska,x,x+greska};
		int yTacke[]={y+(45/2-pol),y-pol,y+(45/2-pol)};
		g.setColor(Color.red);
		g.fillPolygon(xTacke,yTacke, 3);
	}

	@Override
	public int getPoluprecnik() {
		return pol;
	}
	public float getPomeri() {
		return pomeriUsisivac;
	}

}
