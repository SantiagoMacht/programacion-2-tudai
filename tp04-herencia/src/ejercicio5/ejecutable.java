package ejercicio5;
import java.time.LocalDate;

public class ejecutable {

	public static void main(String[] args) {
		ProductoCongeladoNitrogeno productoNitrogeno = new ProductoCongeladoNitrogeno (LocalDate.of(2026,02,23), 122131, LocalDate.of(2024,02,23), "los pollos hermanos", 777777, 3 , "un metodo muy eficaz", 45);
		System.out.println(productoNitrogeno);
	}

}
