package Gaia7;

public class Bateria extends MusikaTresna{

	private int danborKopurua;
	private int platertxoKopurua;
	
	public Bateria(String izena, String marka, double oinarrizkoKostua, int danborKopurua, int platertxoKopurua) {
		super(izena, marka, oinarrizkoKostua);
		this.danborKopurua = danborKopurua;
		this.platertxoKopurua = platertxoKopurua;
	}
	
	@Override
	public double mantentzeKostuaKalkulatu() {
		// TODO Auto-generated method stub
		double prezioa = 0.0;
		prezioa = oinarrizkoKostua + (danborKopurua * 8.0) + (platertxoKopurua * 5.0);
		return prezioa;
	}
	
	public String enseñarNombre() {
		// TODO Auto-generated method stub
		return "Bateria";
	}
	
	public int getDanborKopurua() {
		return danborKopurua;
	}

	public void setDanborKopurua(int danborKopurua) {
		this.danborKopurua = danborKopurua;
	}

	public int getPlatertxoKopurua() {
		return platertxoKopurua;
	}

	public void setPlatertxoKopurua(int platertxoKopurua) {
		this.platertxoKopurua = platertxoKopurua;
	}

	@Override
	public String toString() {
		return "Bateria [danborKopurua=" + danborKopurua + ", platertxoKopurua=" + platertxoKopurua + "]";
	}


	
	
}
