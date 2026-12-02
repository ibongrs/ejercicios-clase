package Gaia7;

public class PremiazkoBidalketa extends Bidalketa {

	public PremiazkoBidalketa(String hartzailea, double distantzia, double pisua) {
		super(hartzailea, distantzia, pisua);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double kostuaKalkulatu() {
		// TODO Auto-generated method stub
		double prezioa = 0.0;
		prezioa =  6.0 + (pisua * 2.0) + (distantzia * 0.04);
		return prezioa;
	}
	
	@Override
	public String nombreMetodoDeEnvio() {
		// TODO Auto-generated method stub
		return "Premiazko Bidalketa";
	}

}
