package mus.gameobjects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import mus.exceptions.CommandExecuteException;
import mus.view.Messages;

public class Mano {
	public static final int MAX_CARTAS_MANO = 4;
	private static final int MAX_PUNTUACION = 330;
	private static final int MAX_CARTA = 9;
	private ArrayList<Carta> mano;
	private int suma;
	private int tipo_pares;	//0 (todo son cartas distintas) - 1 (pareja) - 2 (medias) - 3 (duplex)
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
	
	public int getNumCartas() {
		return mano.size();
	}
	
	public boolean tienePares() {
		return tipo_pares > 0;
	}
	
	public boolean tieneJuego() {
		return suma >= 31;
	}
	
	public void remove(Carta carta) throws CommandExecuteException{
		if(mano.size() > 0) {
			for (Carta c : mano) {
				if(c.equalsCarta(carta)) {
					mano.remove(c);
					suma -= carta.getValor();
					actualizarParesTirarCarta(carta);
					return;
				}
			}
			throw new CommandExecuteException(String.format(Messages.INVALID_CARD, carta));
		}
	}
	
	public void add(Carta carta) {
		if (mano.size() < MAX_CARTAS_MANO) {
			suma += carta.getValor();
			for(int i = 0; i < mano.size(); i++) {
				Carta c = mano.get(i);
			    if (carta.equals(c)) {
			        actualizarPares(carta);
			        break;
			    }
			}
			/*boolean salir = false;
			int i = 0;
			while ((i < mano.size()) && (!salir)) {
			    Carta c = mano.get(i);
			    if (carta.equals(c)) {
			        actualizarPares(carta);
			        salir = true;
			    }
			    i++;
			}
			*/

			mano.add(carta);
			
			if(mano.size() == MAX_CARTAS_MANO)
				ordenarMano();
		}
	}
	
	private void actualizarParesTirarCarta(Carta carta) {
		for(int val : num_pares) {
			if(carta.getEscalaValor() == val) {
				tipo_pares--;
				if(tipo_pares == 0)
					val = 0;
				break;
			}
		}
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

	private void ordenarMano(){
        	Collections.sort(this.mano, new Comparator<Carta>() {
            		@Override
            		public int compare(Carta p1, Carta p2) {
                		return Integer.valueOf(p2.getEscalaValor()).compareTo(Integer.valueOf(p1.getEscalaValor()));
            		}
        	});
   	}
	
	public int puntuarGrande() {
		int p1 = puntuarPrimerDigito(mano.get(0).getEscalaValor());
		int p2 = puntuarSegundoDigito(mano.get(1).getEscalaValor());
		int p3 = puntuarTercerDigito(mano.get(2).getEscalaValor());
		int p4 = mano.get(3).getEscalaValor() - 1;
		int puntuacion = p1 + p2 + p3 + p4;
		return puntuacion;
	}
	
	public int puntuarChica() {		
		int p1 = puntuarPrimerDigito(MAX_CARTA -mano.get(3).getEscalaValor());
		int p2 = puntuarSegundoDigito(MAX_CARTA -mano.get(2).getEscalaValor());
		int p3 = puntuarTercerDigito(MAX_CARTA -mano.get(1).getEscalaValor());
		int p4 = MAX_CARTA - mano.get(0).getEscalaValor() - 1;
		int puntuacion = p1 + p2 + p3 + p4;
		return puntuacion;
	}
	
	private int puntuarPrimerDigito(int d) {
		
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
	
	private int puntuarSegundoDigito(int d) {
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
	
	private int puntuarTercerDigito(int d) {
		int suma = 0;

	    for (int i = 0; i < d; i++) {
	        suma += i;
	    }
	    return suma;
	}
	
	
	public int puntuarPares() {
		if(tipo_pares == 0)		return 0;
		if(tipo_pares == 1)		return num_pares[0];
		if(tipo_pares == 2)		return 8 + num_pares[0];
		if(tipo_pares == 3)		return 16 + puntuarTercerDigito(num_pares[0]-1) + num_pares[1];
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
	
	public int puntosJuego() {
		if(suma == 31)
			return 3;
		return 2;
	}
	
	public int puntosPares() {
		return tipo_pares;
	}
	
	public String toString() {
		StringBuilder m = new StringBuilder();
		for (Carta c : mano)
			m.append(c).append("-");
		return m.toString();
	}
}
