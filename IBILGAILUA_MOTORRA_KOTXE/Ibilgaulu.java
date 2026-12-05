package Gaia7;

abstract class Ibilgaulu {

	protected Motorra motorra;
	protected String modelo;

	public Kolorea getKolorea() {
		return kolorea;
	}

	protected enum Kolorea {
		zuria, beltza, urdina
	}

	protected Kolorea kolorea;

	public abstract String izena();

	public abstract void piztu();

	public Ibilgaulu(Motorra motorra, String modelo, Kolorea kolorea) {
		super();
		this.motorra = motorra;
		this.modelo = modelo;
		this.kolorea = kolorea;
	}

	public Motorra getMotorra() {
		return motorra;
	}

	public void setMotorra(Motorra motorra) {
		this.motorra = motorra;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public void setKolorea(Kolorea kolorea) {
		this.kolorea = kolorea;
	}

	@Override
	public String toString() {
		return "Ibilgaulu [motorra=" + motorra + ", modelo=" + modelo + "]";
	}
}
