package mus.gameobjects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

import mus.exceptions.CommandExecuteException;
import mus.view.Messages;

public class Mano {
	public static final int MAX_CARTAS_MANO = 4;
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
	
	public Mano(Mano mano) throws Exception{
		this();
		for(Carta c : mano.mano)
			this.add(c);
	}
	
	public int getNumCartas() {
		return mano.size();
	}
	
	public Carta getCarta(int pos){
		return mano.get(pos);
	}
	
	public void add(Carta carta) throws Exception {
		if(!manoLlena()) {
			mano.add(carta);
			actualizarSuma(carta);
			actualizarPares(carta);
			if(mano.size() == MAX_CARTAS_MANO)
				ordenarMano();
		}
		else throw new Exception(Messages.MANO_LLENA);
	}
	
	public void remove(Carta carta) throws Exception, CommandExecuteException{
		if(tieneCartas()) {
			for (Carta c : mano) {
				if(c.equals(carta)) {
					mano.remove(c);
					restarSuma(carta);
					actualizarParesTirarCarta(carta);
					return;
				}
			}
			throw new CommandExecuteException(String.format(Messages.CARTA_INVALIDA, carta));
		}
		else throw new Exception(Messages.NO_TIENE_CARTAS);
	}

	private void actualizarParesTirarCarta(Carta carta) {
		for(int val : num_pares) {
			if(carta.getEscalaValor() == val) {
				tipo_pares--;
				if(tipo_pares == 0)		val = 0;
				break;
			}
		}
	}
	
	private void actualizarPares(Carta carta) {
		for(Carta c : mano) {
		    if (carta.equalsEscalaValor(c)) {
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
		        break;
		    }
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
	
	private boolean tieneCartas() {
		return mano.size() > 0;
	}
	
	private boolean manoLlena() {
		return mano.size() == Mano.MAX_CARTAS_MANO;
	}

	private void actualizarSuma(Carta carta) {
		suma += carta.getValor();
	}
	
	private void restarSuma(Carta carta) {
		suma -= carta.getValor();
	}

	////////////////////////////////////////////////////////////
	//// Métodos para puntuar ///
	public boolean tienePares() {
		return tipo_pares > 0;
	}
	
	public boolean tieneJuego() {
		return suma >= 31;
	}
	
	public int puntuarGrande() {
		int p1 = puntuarPrimerDigito(mano.get(0).getEscalaValor());
		int p2 = puntuarSegundoDigito(mano.get(1).getEscalaValor());
		int p3 = puntuarTercerDigito(mano.get(2).getEscalaValor());
		int p4 = mano.get(3).getEscalaValor() - 1;
		return p1 + p2 + p3 + p4;
	}
	
	public int puntuarChica() {		
		int p1 = puntuarPrimerDigito(MAX_CARTA - mano.get(3).getEscalaValor());
		int p2 = puntuarSegundoDigito(MAX_CARTA - mano.get(2).getEscalaValor());
		int p3 = puntuarTercerDigito(MAX_CARTA - mano.get(1).getEscalaValor());
		int p4 = MAX_CARTA - mano.get(0).getEscalaValor() - 1;
		return p1 + p2 + p3 + p4;
	}

	public int puntuarPares() throws Exception{
		if(tipo_pares == 0)		return 0;
		if(tipo_pares == 1)		return num_pares[0];
		if(tipo_pares == 2)		return 8 + num_pares[0];
		if(tipo_pares == 3)		return 16 + puntuarTercerDigito(num_pares[0]-1) + num_pares[1];
		
		else throw new Exception("LOS PARES SE CALCULAN MAL");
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
	
	public int puntosJuego() {
		if(suma == 31)
			return 3;
		return 2;
	}
	
	public int puntosPares() {
		return tipo_pares;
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
	    for (int i = 0; i < d; i++)
	        suma += i;
	    return suma;
	}
	
	public String toString() {
		StringBuilder m = new StringBuilder();
		for (Carta c : mano)
			m.append(c).append("-");
		return m.toString();
	}
}
