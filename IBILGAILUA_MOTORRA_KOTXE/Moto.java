package Gaia7;

public class Moto extends Ibilgaulu {

	public Moto(Motorra motorra, String modelo, Kolorea kolorea) {
		super(motorra, modelo, kolorea);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void piztu() {
		// TODO Auto-generated method stub
		System.out.println(izena() + "pistu da");
	}

	@Override
	public String izena() {
		// TODO Auto-generated method stub
		String resultado = "Moto";
		return resultado;
	}
}
