package ejercicio9;

import java.util.ArrayList;

public class Mazo {
	//Arraylist//
    private ArrayList<Carta> cartas =  new ArrayList<>();
    
    //CONSTRUCTOR//
    public Mazo() {
    	crearBaraja();
    }
    //public Mazo(int tam) {}
    //METODO CREA BARAJA//
    private void crearBaraja() {
        for (Carta.Palos p : Carta.Palos.values()) {
            for (Carta.Rango r : Carta.Rango.values()) {
            cartas.add(new Carta(p,r));
            System.out.println(p+" "+r);
            }
        }
    }
	
	//METODO BARAJEA CARTAS//
	public void barajarCarta(ArrayList<Carta> cartas) {
		
    	int cantCartas = cartas.size();
    	
    	for (int i = 0; i<cantCartas;i++) {
    		int pos = (int) (Math.random() * cantCartas);
    		
    		cartas.set(i,cartas.get(pos));
    	}
	}
	  //GET
    public ArrayList<Carta> getCartas() {
		return cartas;
	}
    
    //SET//
	public void setCartas(ArrayList<Carta> cartas) {
		this.cartas = cartas;
	}
	//Carta tem = Mazo; 
	//Mazo.setCartas(i, Mazo.getCartas(pos));
	//Mazo.setCartas(tem pos);

}