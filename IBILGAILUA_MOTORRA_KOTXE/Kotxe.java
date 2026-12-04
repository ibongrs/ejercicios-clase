package Gaia7;

public class Kotxe extends Ibilgaulu {

	private int ateKop;
	
	public Kotxe(Motorra motorra, String modelo, Kolorea kolorea, int ateKop) {
		super(motorra, modelo, kolorea);
		this.ateKop = ateKop;
	}
	
	public String izena() {
		String resultado = "Kotxea";
		return resultado;
	}
	
	@Override
	public void piztu() {
		// TODO Auto-generated method stub
		System.out.println(izena() + "pistu da");
	}

	public int getAteKop() {
		return ateKop;
	}

	public void setAteKop(int ateKop) {
		this.ateKop = ateKop;
	}

	@Override
	public String toString() {
		return "Kotxe [ateKop=" + ateKop + "]";
	}
}
