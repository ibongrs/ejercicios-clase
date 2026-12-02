package Gaia7;

import java.util.ArrayList;

public class MusikaTresnaApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<MusikaTresna> musikaTresna = new ArrayList<MusikaTresna>();

		Gitarra gitarra1 = new Gitarra("A", "A", 20.99, 2, false);
		musikaTresna.add(gitarra1);
		Gitarra gitarra2 = new Gitarra("B", "B", 49.99, 5, true);
		musikaTresna.add(gitarra2);
		
		Pianoa piano1 = new Pianoa("A", "A", 21.99, 20, false);
		musikaTresna.add(piano1);
		Pianoa piano2 = new Pianoa("B", "B", 61.99, 30, true);
		musikaTresna.add(piano2);
		
		Bateria bateria1 = new Bateria("A", "A", 99.99, 4, 3);
		musikaTresna.add(bateria1);
		Bateria bateria2 = new Bateria("B", "B", 119.99, 5, 4);
		musikaTresna.add(bateria2);
		
		double prezioBatura = 0.0;
		
		System.out.println("========= MUSIKA-TRESNEN ZERRENDA =========");
		for (MusikaTresna musikaTresna2 : musikaTresna) {
			System.out.println("Musika-tresna:" + musikaTresna2.enseñarNombre());
			System.out.println("Marka: " + musikaTresna2.getMarka());
			System.out.println("Mantentze-kostua: " + musikaTresna2.getOinarrizkoKostua());
			System.out.println();
			System.out.println("========= GUZTIZKO EMAITZAK =========");
			
			for (MusikaTresna musikaTresna3 : musikaTresna) {
				prezioBatura += musikaTresna3.getOinarrizkoKostua();
			}
			
		}
		System.out.println("Musika-tresna guztien mantentze-kostua: " + prezioBatura);
	}

}
