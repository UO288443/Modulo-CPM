package uo.cpm.modulo.model;

import java.util.Random;

public class Juego {
	private char[] tablero;
	private int intentosRestantes;
	private char[] simbolos = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H' };
	int cartasReveladas = 0;
	int pizza = 0;
	int entrante = 0;
	int ensalada = 0;
	int postre = 0;
	int bebida = 0;

	public Juego() {
		tablero = new char[16];
		intentosRestantes = 5;
		inicializarTablero();
		pintaTablero();
	}

	private void pintaTablero() {
	    System.out.println("\nEstado actual del tablero:");
        System.out.println("-------------------");
	    
	    for (int i = 0; i < 16; i++) {
	        System.out.print("| " + tablero[i] + " ");
	        
	        if ((i + 1) % 4 == 0) { 
	            System.out.println("|");
	            System.out.println("-------------------");
	        }
	    }
	}


	private void inicializarTablero() {
		// Crear pares de símbolos
		char[] todasLasCartas = new char[16];
		for (int i = 0; i < 8; i++) {
			todasLasCartas[i] = simbolos[i];
			todasLasCartas[i + 8] = simbolos[i];
		}

		// Mezclar las cartas
		Random rand = new Random();
		for (int i = 0; i < todasLasCartas.length; i++) {
			int j = rand.nextInt(todasLasCartas.length);
			char temp = todasLasCartas[i];
			todasLasCartas[i] = todasLasCartas[j];
			todasLasCartas[j] = temp;
		}

		// Colocar las cartas en el tablero
		for (int i = 0; i < 16; i++) {
			tablero[i] = todasLasCartas[i];
		}
	}

	public int getIntentosRestantes() {
		return intentosRestantes;
	}

	public void setIntentosRestantes(int intentosRestantes) {
		this.intentosRestantes = intentosRestantes;
	}

	public int getCartasReveladas() {
		return cartasReveladas;
	}

	public void aumentarCartasRelevadas() {
		cartasReveladas++;
	}

	public boolean finDelJuego() {
		return cartasReveladas == 8 || intentosRestantes == 0;
	}

	public char getCarta(int posicion) {
		if (posicion >= 0 && posicion < 16) {
			return tablero[posicion];
		}
		return ' ';
	}

	public boolean sonCartasIguales(int posicion1, int posicion2) {
		int copia = intentosRestantes;
		intentosRestantes--;
		if (posicion1 >= 0 && posicion1 < 16 && posicion2 >= 0 && posicion2 < 16) {
			if (tablero[posicion1] == tablero[posicion2]) {
				if (copia == 5) {
					pizza++;
				} else if (copia == 4) {
					entrante++;
				} else if (copia == 3) {
					ensalada++;
				} else if (copia == 2) {
					postre++;
				} else if (copia == 1) {
					bebida++;
				}
				return true;
			}
		}
		return false;
	}

	public int getBebida() {
		return bebida;
	}

	public int getEnsalada() {
		return ensalada;
	}

	public int getEntrante() {
		return entrante;
	}

	public int getPizza() {
		return pizza;
	}

	public int getPostre() {
		return postre;
	}
}