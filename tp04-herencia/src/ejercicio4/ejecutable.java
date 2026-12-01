package ejercicio4;

import java.time.LocalDate;

public class ejecutable {

	public static void main(String[] args) {
		Futbolista futbolista1 = new Futbolista ("julian alvarez", 12345, LocalDate.of(2003,4,25), new Estado (true, true, true), "delantero", "izquierda", 6);
		Entrenador entrenador1 = new Entrenador ("leonel scaloni", 12234, LocalDate.of(1978,5,23), new Estado (true, false, true), 3463636);
		Masajista masajista1 = new Masajista("ricardo fort", 64564, LocalDate.of(1998, 2, 23), new Estado (false, true, false), "titulo masajista profesional", 3); 
		
		System.out.println(futbolista1.puedeParticiparEvento());
		System.out.println(entrenador1.puedeParticiparEvento());
		System.out.println(masajista1.puedeParticiparEvento());
	}

}
