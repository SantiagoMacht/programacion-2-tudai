package ejercicio1;
import java.time.LocalDate;

public class ejecutable {

	public static void main(String[] args) {
		System.out.println(Jardin.getContadorId());
		Jardin planta1 = new Jardin("plantaCientifica3mil", "planta", "arg", LocalDate.of(2024,9,9));
		Jardin planta2 = new Jardin("plantaCientifica4mil", "planta2", "arg", LocalDate.of(2024,9,9));
		Jardin planta3 = new Jardin("plantaCientifica5mil", "planta3", "arg", LocalDate.of(2024,9,9));
		System.out.println(planta1);
		System.out.println(planta2);
		System.out.println(planta3);
	}

}
