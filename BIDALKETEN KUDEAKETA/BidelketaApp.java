package Gaia7;

import java.util.ArrayList;
import java.util.Iterator;

public class BidelketaApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<Bidalketa> gorde = new ArrayList<Bidalketa>();
		Gutuna gutuna1 = new Gutuna("Ibon", 30.5, 2.0);
		gorde.add(gutuna1);
		Gutuna gutuna2 = new Gutuna("Unai", 20.2, 10.0);
		gorde.add(gutuna2);
		
		Paketea paketa1 = new Paketea("Muri", 30.5, 2.0);
		gorde.add(paketa1);
		Paketea paketa2 = new Paketea("Antetabas", 20.2, 10.0);
		gorde.add(paketa2);
		
		PremiazkoBidalketa premia1 = new PremiazkoBidalketa("Sonia", 30.5, 2.0);
		gorde.add(premia1);
		PremiazkoBidalketa premia2 = new PremiazkoBidalketa("Joseba", 20.2, 10.0);
		gorde.add(premia2);
		System.out.println("====== BIDALKETA INFORMAZIOA =======");
		for (Bidalketa bidalketa : gorde) {
			System.out.println();
			System.out.println("Bidalketa mota: " + bidalketa.nombreMetodoDeEnvio());
			System.out.println("Hartzailea: " + bidalketa.getHartzailea());
			System.out.println("Distantzia: " + bidalketa.getDistantzia() + " km");
			System.out.println("Pisua: " + bidalketa.getPisua() + " kg");
			System.out.println(" Kostua: " + bidalketa.kostuaKalkulatu() + " €");
			
		}
		
		
	}

}
