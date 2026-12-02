package Gaia7;

public class Gitarra extends MusikaTresna {

	private int sokaKopurua;
	private boolean elektrikoa;
	

	public Gitarra(String izena, String marka, double oinarrizkoKostua, int sokaKopurua, boolean elektrikoa) {
		super(izena, marka, oinarrizkoKostua);
		this.sokaKopurua = sokaKopurua;
		this.elektrikoa = elektrikoa;
	}

	@Override
	public double mantentzeKostuaKalkulatu() {
		// TODO Auto-generated method stub
		double prezioa = 0.0;
		prezioa = oinarrizkoKostua + (sokaKopurua * 2.0);
		if(this.elektrikoa == true) {
			System.out.println("Se te añadió un extra por ser electronica ");
			prezioa += 15;
		}
		return prezioa;
	}

	public String enseñarNombre() {
		// TODO Auto-generated method stub
		return "Gitarra";
	}
	
	public int getSokaKopurua() {
		return sokaKopurua;
	}

	public void setSokaKopurua(int sokaKopurua) {
		this.sokaKopurua = sokaKopurua;
	}

	public boolean isElektrikoa() {
		return elektrikoa;
	}

	public void setElektrikoa(boolean elektrikoa) {
		this.elektrikoa = elektrikoa;
	}






	
	
	
}