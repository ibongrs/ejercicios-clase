package Gaia7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import Gaia7.Ibilgaulu.Kolorea;

public class IbilgauluMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Ibilgaulu> newIbilgaulu = new ArrayList<Ibilgaulu>();

		Motorra motorra1 = new Motorra(16.1, "España");
		Motorra motorra2 = new Motorra(6.1, "Francia");
		Motorra motorra3 = new Motorra(1.1, "Portugal");
		Motorra motorra4 = new Motorra(6.1, "Alemania");
		Motorra motorra5 = new Motorra(6.1, "Lituania");
		Motorra motorra6 = new Motorra(6.1, "Ucrania");

		Kotxe kotxe1 = new Kotxe(motorra1, "Si", Kolorea.beltza, 1);
		newIbilgaulu.add(kotxe1);
		Kotxe kotxe2 = new Kotxe(motorra2, "Hola", Kolorea.urdina, 2);
		newIbilgaulu.add(kotxe2);
		Kotxe kotxe3 = new Kotxe(motorra3, "Adios", Kolorea.zuria, 3);
		newIbilgaulu.add(kotxe3);

		Moto moto1 = new Moto(motorra4, "Nuevo", Kolorea.beltza);
		newIbilgaulu.add(moto1);
		Moto moto2 = new Moto(motorra5, "OSAS", Kolorea.zuria);
		newIbilgaulu.add(moto2);
		Moto moto3 = new Moto(motorra6, "Chi", Kolorea.urdina);
		newIbilgaulu.add(moto3);

		int opcion = 0;
		String katea = "";
		Scanner teklatua = new Scanner(System.in);
		do {
			System.out.println("Mete opcion: ");
			katea = teklatua.nextLine();
			opcion = Integer.parseInt(katea);

			menu(opcion, newIbilgaulu, Kolorea.beltza);
			
		} while (opcion != 0);
	}

	public static void maxZilin(ArrayList<Ibilgaulu> newIbilgaulu) {
//guardo toda la informacion del coche para q no solo printe los numeros, sino todo el coche
		Ibilgaulu max = newIbilgaulu.get(0);
		for (Ibilgaulu ibilgaulu : newIbilgaulu) {
			if (ibilgaulu.getMotorra().getZilindrada() > max.getMotorra().getZilindrada()) {
				max = ibilgaulu;
			}
		}
		System.out.println("Maxima Cilindrada: " + max);
	}

	public static void minZilin(ArrayList<Ibilgaulu> newIbilgaulu) {
		Ibilgaulu min = newIbilgaulu.get(0);
		for (Ibilgaulu ibilgaulu : newIbilgaulu) {
			if (ibilgaulu.getMotorra().getZilindrada() < min.getMotorra().getZilindrada()) {
				min = ibilgaulu;
			}
		}
		System.out.println("Minima Cilindrada: " + min);
	}

	public static void ordenatuZilin(ArrayList<Ibilgaulu> newIbilgaulu) {
		// desisto de este, fumadon
	}

	public static void bilatuKolor(Kolorea kolor, ArrayList<Ibilgaulu> newIbilgaulu) {
		if (!kolor.equals("zuria") || !kolor.equals("beltza") || !kolor.equals("urdina")) {
			System.out.println("no es un color válido");
		} else {
			for (Ibilgaulu ibilgaulu : newIbilgaulu) {
				if (ibilgaulu.getKolorea() == kolor) {
					System.out.println(ibilgaulu);
				}
			}
		}
	}
	
	public static void menu(int opcion, ArrayList<Ibilgaulu> newIbilgaulu, Kolorea kolor) {
		switch (opcion) {
		case 1: {
			maxZilin(newIbilgaulu);
			break;
		}
		case 2: {
			minZilin(newIbilgaulu);
			break;
		}
		case 3: {
			ordenatuZilin(newIbilgaulu);
			break;
		}
		case 4: {
			bilatuKolor(kolor, newIbilgaulu);
			break;
		}
		default:
			System.out.println("Error, mete una opcion valida");
		}
	}
}
