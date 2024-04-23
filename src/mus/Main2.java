package mus;

public class Main2 {
	public static void main(String[] args) {
        int puntos = puntuarGrande(8);
        System.out.println(puntos);
    }
	
	public static int puntuarGrande(int d) {
		int p1 = puntuarPrimerDigito(d);
		int p2 = puntuarSegundoDigito(d);
		int p3 = puntuarTercerDigito(d);
		int p4 = d - 1;
		return p1 + p2 + p3 + p4;
	}
	
	private static int puntuarPrimerDigito(int d) {
		int c1 = 1;
		int c2 = 0;
		int suma = 1;
		int x;
		for (int i = 2; i < d; i++) {
			x = c1 + (c1 - c2) + i;
			suma += x;
			c2 = c1;
			c1 = x;
		}
		return suma;
	}
	
	private static int puntuarSegundoDigito(int d) {
		int c1 = 1;
		int suma = 1;
		int x;
		for (int i = 2; i < d; i++) {
			x = c1 + i;
			suma += x;
			c1 = x;
		}
		return suma;
	}
	
	private static int puntuarTercerDigito(int d) {
		int suma = 0;
		for (int i = 0; i < d; i++)
			suma += i;
		return suma;
	}
}