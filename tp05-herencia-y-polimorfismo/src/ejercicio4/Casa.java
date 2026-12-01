package ejercicio4;
import java.util.ArrayList;

public class Casa {
	private String nombre;
	private int capacidad;
	private int id;
	private int idCasaEnemiga;
	private Cualidad cualidades;
	private static ArrayList<Casa> casas = new ArrayList<>();
	private static ArrayList<Alumno> alumnos = new ArrayList<>();
	private static int contadorId;
	
	public Casa (String nombre, int capacidad, int idCasaEnemiga, Cualidad cualidades) {
		this.nombre = nombre;
		this.capacidad = capacidad;
		Casa.incrementarContador();
		this.id = contadorId;
		this.idCasaEnemiga = idCasaEnemiga;
		this.cualidades = cualidades;
		casas.add(this);
	}
	
	public static void incrementarContador() {
		contadorId++;
	}
	
	public static String obtenerNombreCasaEnemiga(int idCasa, int idCasaEnemiga) {
		if(idCasa != idCasaEnemiga) {
			return Casa.obtenerNombreCasaId(idCasaEnemiga);
		}
		return "no se puede asignar la misma casa como enemiga";
	}
	
	public static String obtenerNombreCasaId(int idCasa) {
		int idAux;
		String nombre = "no tiene casa";
		for(int i = 0; i < casas.size(); i++) {
			idAux = casas.get(i).getId();
			if(idAux == idCasa) {
				nombre = casas.get(i).getNombre();
			}
		}
		return nombre;
	}
	
	public static int casaSePuedeAsignar(Cualidad cualidades) {
		for(int i = 0; i < casas.size(); i++) {
			Cualidad cualidadesCasa = casas.get(i).getCualidades();
			if (cualidadesCasa.isCualidad1() == cualidades.isCualidad1() &&
		            cualidadesCasa.isCualidad2() == cualidades.isCualidad2() &&
		            cualidadesCasa.isCualidad3() == cualidades.isCualidad3() &&
		            cualidadesCasa.isCualidadPuraSangre() == cualidades.isCualidadPuraSangre() &&
		            casas.get(i).getCapacidad() > 0) {
		            return casas.get(i).getId();
			}
		}
		return 0;
	}
	
	public static void alumnoAsignado(Alumno alumno) {
		alumnos.add(alumno);
		alumno.setAsignado(true);
	}
	
	public static int obtenerCapacidadId(int id) {
		int idAux;
		for(int i = 0; i < casas.size(); i++) {
			idAux = casas.get(i).getId();
			if(idAux == id) {
				return casas.get(i).getCapacidad();
			}
		}
		return 0;
	}
	
	public static void disminuirCapacidadCasaId(int id) {
		int idAux; int cap;
		for(int i = 0; i < casas.size(); i++) {
			idAux = casas.get(i).getId();
			if(idAux == id) {
				cap = casas.get(i).getCapacidad();
				casas.get(i).setCapacidad(cap - 1);
			}
		}
	}
	
	public String toString() {
		return "Nombre = "+ getNombre()+ "\n" +
				" id = "+getId()+ "\n" +
				" capacidad = "+getCapacidad()+ "\n" +
				" casa enemiga = "+obtenerNombreCasaEnemiga(getId(),getIdCasaEnemiga());
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdCasaEnemiga() {
		return idCasaEnemiga;
	}

	public void setIdCasaEnemiga(int idCasaEnemiga) {
		this.idCasaEnemiga = idCasaEnemiga;
	}

	public static int getContadorId() {
		return contadorId;
	}

	public static void setContadorId(int contadorId) {
		Casa.contadorId = contadorId;
	}

	public Cualidad getCualidades() {
		return cualidades;
	}

	public void setCualidades(Cualidad cualidades) {
		this.cualidades = cualidades;
	}

	public static ArrayList<Casa> getCasas() {
		return casas;
	}

	public static void setCasas(ArrayList<Casa> casas) {
		Casa.casas = casas;
	}
	
	
}
