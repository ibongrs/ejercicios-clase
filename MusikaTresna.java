package Gaia7;

abstract class MusikaTresna {

	protected String izena;
	protected String marka;
	protected double oinarrizkoKostua;
	public MusikaTresna(String izena, String marka, double oinarrizkoKostua) {
		super();
		this.izena = izena;
		this.marka = marka;
		this.oinarrizkoKostua = oinarrizkoKostua;
	}
	


	public abstract double mantentzeKostuaKalkulatu();
	public abstract String enseñarNombre();
	
	public String getIzena() {
		return izena;
	}


	public void setIzena(String izena) {
		this.izena = izena;
	}


	public String getMarka() {
		return marka;
	}


	public void setMarka(String marka) {
		this.marka = marka;
	}


	public double getOinarrizkoKostua() {
		return oinarrizkoKostua;
	}


	public void setOinarrizkoKostua(double oinarrizkoKostua) {
		this.oinarrizkoKostua = oinarrizkoKostua;
	}


	@Override
	public String toString() {
		return "MusikaTresna [izena=" + izena + ", marka=" + marka + ", oinarrizkoKostua=" + oinarrizkoKostua + "]";
	}
	
	
}