package mus;

public class Main2 {
	public static void main(String[] args) {
        System.out.println(puntuarGrande(8, 8, 8, 8));
        System.out.println(puntuarPares(3, 8, 8));
        System.out.println(puntuarPares(3, 8, 7));
    }
	
	public static int puntuarPares(int tipoPares, int p0, int p1){
		if(tipoPares == 1)		return p0;
		if(tipoPares == 2)		return 8 + p0;
		if(tipoPares == 3)		return 16 + puntuarTercerDigito(p0-1) + p1;
		return 0;
	}
	
	public static int puntuarGrande(int p, int s, int t, int c) {
		int p1 = puntuarPrimerDigito(p);
		int p2 = puntuarSegundoDigito(s);
		int p3 = puntuarTercerDigito(t);
		int p4 = c - 1;
		return p1 + p2 + p3 + p4;
	}
	
	private static  int puntuarPrimerDigito(int d) {
		int c1 = 1;
		int c2 = 0;
		int suma = 1;
		int x;
		for (int i = 2; i <= d; i++) {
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
		for (int i = 2; i <= d; i++) {
			x = c1 + i;
			suma += x;
			c1 = x;
		}
		return suma;
	}
	
	private static int puntuarTercerDigito(int d) {
		int suma = 0;
		for (int i = 0; i <= d; i++)
			suma += i;
		return suma;
	}
}