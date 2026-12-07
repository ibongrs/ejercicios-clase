package GarapenIngurunea;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UtilidadesTest {

	@Test
	void testSumarParesNull() {
		int resultado = Utilidades.sumarPares(null);
		int esperado = 0;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void testSumarParesNormal() {
		int[]numeros = {5, 2, 3, 1};
		int resultado = Utilidades.sumarPares(numeros);
		int esperado = 2;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void testSumarParesNegativo() {
		int[]numeros = {5, 2, 3, 1, -1};
		int resultado = Utilidades.sumarPares(numeros);
		int esperado = 2;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void testSumarParesSinPares() {
		int[]numeros = {5, 3, 7};
		int resultado = Utilidades.sumarPares(numeros);
		int esperado = 0;
		assertEquals(esperado, resultado);
	}

//================================================================
	
	@Test
	void testCalcularMediaNull() {
		//double[] numeros = {}; 
		double resultado = Utilidades.calcularMedia(null);
		double esperado = Double.NaN;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void testCalcularMediaNormal() {
		double[] numeros = {2.2, 3.3}; 
		double resultado = Utilidades.calcularMedia(numeros);
		double esperado = 2.75;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void testCalcularMediaFueraDeRango() {
		double[] numeros = {-1.0, 2.0}; 
		double resultado = Utilidades.calcularMedia(numeros);
		double esperado = 2.0;
		assertEquals(esperado, resultado);
	}

	//================================================================
	
	@Test
	void esPalindromoNull() {
		String s = null;
		boolean resultado = Utilidades.esPalindromo(s);
		boolean esperado = false;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void esPalindromoNormalMayusculas() {
		String s = "Hola";
		boolean resultado = Utilidades.esPalindromo(s);
		boolean esperado = false;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void esPalindromoNormalTildes() {
		String s = "ama";
		boolean resultado = Utilidades.esPalindromo(s);
		boolean esperado = false;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void esPalindromoNormalMasDeUnaPalabra() {
		String s = "Hóla Mundo";
		boolean resultado = Utilidades.esPalindromo(s);
		boolean esperado = false;
		assertEquals(esperado, resultado);
	}
	
	@Test
	void esPalindromoNormalNumeros() {
		String s = "1111";
		boolean resultado = Utilidades.esPalindromo(s);
		boolean esperado = true;
		assertEquals(esperado, resultado);
	}
	@Test
	void testEsPalindromo() {
		
	}

}
