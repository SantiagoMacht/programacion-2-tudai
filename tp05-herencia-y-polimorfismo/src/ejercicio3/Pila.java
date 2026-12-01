package ejercicio3;
import java.util.ArrayList;

public class Pila {
	private static ArrayList<Object> elementos = new ArrayList<>();
	
	public static void push(Object o) {
		elementos.add(o);
	}
	
	public static Object pop() {
		return elementos.remove(elementos.size()-1);
	}
	
	public static Object top() {
		return elementos.get(elementos.size());
	}
	
	public static int size() {
		int cant = 0;
		cant = elementos.size();
		return cant;
	}
	
	public static Pila copy() {
		Pila copia = new Pila();
		for(int i = 0; i < elementos.size(); i++) {
			copia.push(elementos.get(i));
		}
		return copia;
	}
	
	public static Pila reverse() {
		Pila copiaInvertida = new Pila();
		for(int i = elementos.size(); i >= 0; i++) {
			copiaInvertida.push(elementos.get(i));
		}
		return copiaInvertida;
	}
	
	
}
