package Gaia7;

public class Paketea extends Bidalketa {

	public Paketea(String hartzailea, double distantzia, double pisua) {
		super(hartzailea, distantzia, pisua);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double kostuaKalkulatu() {
		// TODO Auto-generated method stub
		double prezioa = 0.0;
		prezioa = 3.0 + (pisua * 1.5) + (distantzia * 0.02);
		return prezioa;
	}
	
	@Override
	public String nombreMetodoDeEnvio() {
		// TODO Auto-generated method stub
		return "Paketea";
	}

}
