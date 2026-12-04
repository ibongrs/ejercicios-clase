package Gaia7;

import java.util.ArrayList;

import Gaia7.Ibilgaulu.Kolorea;

public class IbilgauluMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Ibilgaulu> newIbilgaulu = new ArrayList<Ibilgaulu>();
		
		Motorra motorra1 = new Motorra(16.1, "España");
		Motorra motorra2 = new Motorra(6.1, "Francia");
		Motorra motorra3 = new Motorra(6.1, "Portugal");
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
		
		//CONTINUAR EN CASA, FALTA 2 motos mas y lo q venga.
	}

}
