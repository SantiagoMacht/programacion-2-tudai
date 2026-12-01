package ejercicio4;

public class Selector {
	
	public static void asignarAlumno(Alumno alumno) {
		int casaAsignar = Casa.casaSePuedeAsignar(alumno.getCualidades()); 
			Casa.alumnoAsignado(alumno);
			Casa.disminuirCapacidadCasaId(casaAsignar);
			alumno.setCasa(Casa.obtenerNombreCasaId(casaAsignar));
	}
}
