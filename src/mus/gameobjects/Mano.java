package mus.gameobjects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Mano {
	public static final int MAX_CARTAS_MANO = 4;
	private ArrayList<Carta> mano;
	private int suma;
	private int tipo_pares;	//0 cartas distintas - 1 pareja - 2 medias - 3 duplex
	private int[] num_pares; //el numero de la pareja, medias o duplex.
	
	public Mano() {
		mano = new ArrayList<Carta>(4);
		suma = 0;
		tipo_pares = 0;
		num_pares = new int[2];
		Arrays.fill(num_pares, 0);
	}
	
	public Mano(int[] indices, List<Integer> cartas) {
		for(int i = 0; i < Mano.MAX_CARTAS_MANO; i++)
			mano.add(new Carta(cartas.get(indices[i])));
	}

	public ArrayList<Carta> getMano(){
		return mano;
	}
	
	public int getSuma() {
		return suma;
	}
	
	public int getNumCartas() {
		return mano.size();
	}
	
	public boolean tienePares() {
		return tipo_pares > 0;
	}
	
	public boolean tieneJuego() {
		return suma >= 31;
	}
	
	public void remove(Carta carta) {
		if(mano.size() > 0)
			mano.remove(carta);
		else
			System.out.println("Al jugador no le quedan cartas");
	}
	
	public void add(Carta carta) {
		if (mano.size() < MAX_CARTAS_MANO) {
			mano.add(carta);
			suma += carta.getValor();
			for(Carta c : mano) {
				if (carta.equals(c))
					actualizarPares(carta);
			}
			if(mano.size() == MAX_CARTAS_MANO)
				ordenarMano();
		}
		else
			System.out.println("El jugador ya tiene 4 cartas");
	}
	
	private void actualizarPares(Carta carta) {
		if(tipo_pares == 0) {
			tipo_pares = 1;
			num_pares[0] = carta.getEscalaValor();
		}
		else if(tipo_pares == 1) {
			if(num_pares[0] == carta.getEscalaValor())
				tipo_pares = 2;
			else {
				tipo_pares = 3;
				num_pares[1] = carta.getEscalaValor();
				if(num_pares[1] > num_pares[0]) {
					int aux = num_pares[0];
					num_pares[0] = num_pares[1];
					num_pares[1] = aux;
				}
			}
		}
		else if(tipo_pares == 2) {
			tipo_pares = 3;
			num_pares[1] = num_pares[0];
		}
	}

	public void ordenarMano(){
        	Collections.sort(this.mano, new Comparator<Carta>() {
            		@Override
            		public int compare(Carta p1, Carta p2) {
                		return Integer.valueOf(p2.getValor()).compareTo(Integer.valueOf(p1.getValor()));
            		}
        	});
   	}
	
	public int puntuarGrande() {
		return 512*mano.get(0).getEscalaValor() +
				64*mano.get(1).getEscalaValor() +
				8*mano.get(2).getEscalaValor() +
				mano.get(3).getEscalaValor(); 
	}
	
	public int puntuarChica() {
		return -512*(mano.get(3).getEscalaValor()-9) +
				-64*(mano.get(2).getEscalaValor()-9) +
				-8*(mano.get(1).getEscalaValor()-9) +
				-(mano.get(0).getEscalaValor()-9); 
	}
	
	public int puntuarPares() {
		if(tipo_pares == 0)		return 0;
		if(tipo_pares == 1)		return num_pares[0];
		if(tipo_pares == 2)		return 12 + num_pares[0];
		if(tipo_pares == 3)		return 22 + 2*num_pares[0] + num_pares[1];
		System.out.println("algo ha ido mal puntuando pares");
		return -1;
	}

	public int puntuarJuego(){
		if (esLaReal()) return 11;
		else if(suma == 31)return 10;
		else if(suma == 32)return 9;
		else if(!tieneJuego()) return 0;
		return suma - 32;
	}
	
	public int puntuarPunto(){
		return suma;
	}
	
	private boolean esLaReal() {
		int sietes = 0;
		int sotas = 0;
		for (Carta c : mano) {
			int num = c.getNumero();
			if(num == 7) sietes++;
			else if(num == 10) sotas++;
			else return false;
		}
		return sietes == 3 && sotas == 1;
	}
	
	public String toString() {
		StringBuilder m = new StringBuilder();
		for (Carta c : mano)
			m.append(c).append("-");
		return m.toString();
	}
}
