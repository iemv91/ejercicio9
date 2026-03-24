package ejercicio9;

import java.util.ArrayList;

import ejercicio9.Carta.Palos;
import ejercicio9.Carta.Rango;

public class PrincipalCartas {

	public static void main(String[] args) {
		Carta carta1 = new Carta(Palos.CORAZON,Rango.AS);
		Carta carta2 = new Carta(Palos.CORAZON,Rango.DOS);
		Carta carta3 = new Carta(Palos.CORAZON,Rango.TRES);
		Carta carta4 = new Carta(Palos.CORAZON,Rango.CUATRO);
		Mazo mazo1 = new Mazo();
		Mazo m = new Mazo();
		System.out.println(carta1.toString());
		System.out.println("");
		
		//carta1.MostrarCarta(Palos.CORAZON,Rango.AS);
		ArrayList<Carta> cartas = new ArrayList<>();
		cartas.add(carta1);
		cartas.add(carta2);
		cartas.add(carta3);
		cartas.add(carta4);
		int cantCartas = cartas.size();
		System.out.println(cartas);
    	for (int i = 0; i<cantCartas;i++) {
    		int pos = (int) (Math.random() * cantCartas);
    		cartas.set(pos,cartas.get(i));
    		System.out.println("saco una carta de la posición "+i+" y la pongo en la posición "+pos);
    	}
    	System.out.println("");
    	
    	System.out.println(cartas);
	}

}
