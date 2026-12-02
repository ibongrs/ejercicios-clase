package Gaia7;

public class Pianoa extends MusikaTresna {

	private int teklakKopurua;
	private boolean isatsduna;
	
	public Pianoa(String izena, String marka, double oinarrizkoKostua, int teklakKopurua, boolean isatsduna) {
		super(izena, marka, oinarrizkoKostua);
		this.teklakKopurua = teklakKopurua;
		this.isatsduna = isatsduna;
	}

	@Override
	public double mantentzeKostuaKalkulatu() {
		// TODO Auto-generated method stub
		double prezioa = 0.0;
		prezioa = oinarrizkoKostua + (teklakKopurua * 0.10);
		if(this.isatsduna == true) {
			prezioa += 50;
		}
		return prezioa;
	}

	@Override
	public String enseñarNombre() {
		// TODO Auto-generated method stub
		return "Piano";
	}

	
	
	
}