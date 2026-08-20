package domaciV1;

import java.util.ArrayList;

public class SkupFigura {
	ArrayList<Figura> figure;
	Figura figTek=null;
	private int indeks;
	private int brElem;
	public SkupFigura() {
		figure= new ArrayList<>();
		brElem=0;
	}
	
	public void prvaTekuca() {
		figTek=figure.get(1);
		indeks=1;
	}
	
	public void sledecaTekuca() throws NoNext{
		if(!imaSledeca()) throw new NoNext(); 
		figTek=figure.get(++indeks);
	}
	public Figura getTekuca() {
		return figTek;
	}
	public boolean imaSledeca() {
		int indeks=figure.indexOf(figTek);
		return figure.get(++indeks)!=null;
	}
	public void dodaj(Figura f){
		figTek=f;
		boolean isOverlapping=false;
		boolean added=false;
		for(Figura fig:figure) {
			if(postoji(f)) {
				added=true;
			}
			if(f.obuhvata(fig)||f.preklapa(fig)) {
		        isOverlapping = true;
		        break;
			}
		}
		if (!isOverlapping && !added) {
			brElem++;
	        figure.add(f);
	    }
	}
	
	public void isprazniSkup() {
		figure.clear();
	}
	public boolean postoji(Figura f) {
		return figure.contains(f);
	}
	public boolean izbaci(Figura f) {
		brElem--;
		return figure.remove(f);
	}
	public int getBrElem() {
		return brElem;
	}
}
