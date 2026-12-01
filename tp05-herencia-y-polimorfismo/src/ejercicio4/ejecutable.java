package ejercicio4;

public class ejecutable {

	public static void main(String[] args) {
		Casa casa1 = new Casa("jafelpaf", 12, 0, new Cualidad (true, false, false, false));//la casa 1 tiene las mismas cualidades que el alumno 1 para probar nomas
		Casa casa2 = new Casa("grifindor", 12, 1, new Cualidad (false, true, false, false));
		Casa casa3 = new Casa("sliterin", 12, 2, new Cualidad (false, false, true, false));
		Casa casa4 = new Casa("revenclow", 12, 3, new Cualidad (false, false, false, true));
		
		Alumno alumno1 = new Alumno("juan", true, new Cualidad (true, false, false, false));//no probe si no tiene cualidades o si tiene mas de una
		Alumno alumno2 = new Alumno("carlos", true, new Cualidad (false, true, false, false));//de todas maneras debe estar mal lo de las cualidades
		Alumno alumno3 = new Alumno("hernan", true, new Cualidad (false, false, true, false));
		Alumno alumno4 = new Alumno("mario", true, new Cualidad (false, false, false, true));
		
		Selector.asignarAlumno(alumno1);
		Selector.asignarAlumno(alumno2);
		Selector.asignarAlumno(alumno3);
		Selector.asignarAlumno(alumno4);
		
		System.out.println("------casas");
		
		System.out.println(casa1);
		System.out.println(casa2);
		System.out.println(casa3);
		System.out.println(casa4);
		
		System.out.println("------alumnos");
		
		System.out.println(alumno1);
		System.out.println(alumno2);
		System.out.println(alumno3);
		System.out.println(alumno4);
		
		
		
	}

}
