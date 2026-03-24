package ejercicio9;

public class Carta {
		public enum Palos{CORAZON, DIAMANTE, TREBOL, PICA}
		public enum Rango{AS,DOS,TRES,CUATRO,CINCO,SEIS,SIETE,OCHO,NUEVE,DIEZ,JOTA,Q, K}
		
		public static final String ROJO = "\u001B[31m";
		public static final String NEGRITA = "\\u001B[1m";
		public static final String RESET = "\u001B[0m"; 
			//CAMPOS//
			private Palos palos;
			private Rango rango;
			
			 //CONSTRUCTOR//
			public Carta(Palos palos, Rango rango) {
				this.palos = palos;
				this.rango = rango;
				//MostrarCarta(palos,rango);
			}
			//-----------------------------------//
			 @Override
			 public String toString() {
				 return rango + " de " + palos;
		      }
			 
			 public String modeloCorazon() {
			String modelo =   " ------------------- "
							+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-      .+-=+       -\r\n"
					 		+ "-       %%%%       -\r\n"
					 		+ "-        ::        -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ "-                  -\r\n"
					 		+ " ------------------- ";
			return modelo;
			
			 }
			 public void MostrarCarta(Palos palos, Rango rango) {
				 switch (palos) {
				 	case CORAZON:
					if (rango == this.rango.AS) {		
				 System.out.println(ROJO +modeloCorazon()+ RESET); 
		
				 		}
				 		if (rango == this.rango.DOS) {
				 			
				 System.out.println(ROJO +"-                  -\r\n"
				 		+ "-                  -\r\n"
				 		+ "-  2               -\r\n"
				 		+ "- 2 2              -\r\n"
				 		+ "-                  -\r\n"
				 		+ "-                  -\r\n"
				 		+ "-      .+-=+       -\r\n"
				 		+ "-       %%%%       -\r\n"
				 		+ "-        ::        -\r\n"
				 		+ "-                  -\r\n"
				 		+ "-                  -\r\n"
				 		+ "-                  -\r\n"
				 		+ "-               2  -\r\n"
				 		+ "-              2 2 -\r\n"
				 		+ "-----------------------"+ RESET);	
				 			
				 		}
	}
}
			 
			 //--------------------//
			//GET CARTA//
			public Palos getPalos() {
				return palos;
			}
			//GET CARTA//
			public Rango getRango() {
				return rango;
			}
			//---------------------------------//
			
	
			
	
	}
		
		

