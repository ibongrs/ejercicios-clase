package Gaia7;

public class Motorra {

	private double zilindrada;
	private String herrialde;
	
	
	public Motorra(double zilindrada, String herrialde) {
		super();
		this.zilindrada = zilindrada;
		this.herrialde = herrialde;
	}
	public double getZilindrada() {
		return zilindrada;
	}
	public void setZilindrada(double zilindrada) {
		this.zilindrada = zilindrada;
	}
	public String getHerrialde() {
		return herrialde;
	}
	public void setHerrialde(String herrialde) {
		this.herrialde = herrialde;
	}
	@Override
	public String toString() {
		return "Motorra [zilindrada=" + zilindrada + ", herrialde=" + herrialde + "]";
	}
	
	
}
