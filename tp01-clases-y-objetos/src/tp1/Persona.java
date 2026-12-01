package tp1;
import java.time.LocalDate;
public class Persona {
	
	public static void main(String[] args) {
		Persona persona = new Persona (12345678);
		System.out.println(persona);
	}
	
	int dni;
	int edad;
	LocalDate fechaNacimiento;
	String genero;
	String nombre;
	int peso;
	int altura;
	
	public Persona (int dni) {
		this.dni = dni;
		this.edad = 0;
		this.fechaNacimiento = LocalDate.of(2000, 1, 1);
		this.genero = "femenino";
		this.nombre = "N N";
		this.peso = 1;
		this.altura = 1;
	}
	
	
	public Persona (int dni, String nombre, LocalDate fechaNacimiento) {
		this.dni = dni;
		this.nombre = nombre;
		this.fechaNacimiento= fechaNacimiento;
	}
	
	public Persona (int dni, String nombre) {
		this.dni = dni;
		this.nombre = nombre;
	}
	
	public double masaCorporal() {
		return (this.peso/((this.altura)*(this.altura)));
	}
	
	public boolean enForma() {
		double imc; 
		imc = this.masaCorporal();
		return (imc >= 18.5 && imc <= 25);
	}
	
	public boolean cumpleAnios () {
		return (this.fechaNacimiento.getMonthValue() == LocalDate.now().getMonthValue() &&
				this.fechaNacimiento.getDayOfMonth()== LocalDate.now().getDayOfMonth());
	}
	
	public int cantAnios () {
		int añoPersona;
		int añoActual;
		int mesPersona;
		int mesActual;
		int diaPersona;
		int diaActual;
		int anios = 0;
		
		añoPersona = this.fechaNacimiento.getYear();
		añoActual = LocalDate.now().getYear();
		anios = (añoActual - añoPersona);
		
		if(anios > 0) {
			mesPersona = this.fechaNacimiento.getMonthValue();
			mesActual = LocalDate.now().getMonthValue();
			
			if(mesActual > mesPersona) {
				return anios;
			}
			
			else if (mesActual < mesPersona) {
				return anios - 1;
			}
			
			else {
				diaPersona = this.fechaNacimiento.getDayOfMonth();
				diaActual = LocalDate.now().getDayOfMonth();
				if(diaActual >= diaPersona) {
					return anios;
				} else {
					return anios - 1;
				}
			}
		}
		else {return anios;}
		
	}
	
	public boolean esMayor() {
		return(cantAnios() >= 18);
	}
	
	public boolean puedeVotar() {
		return(cantAnios() >= 16);
	}
	
	public boolean esCoherente() {
		return(cantAnios() == edad);
	}
	
	public void setNombre (String nombre) {
		this.nombre = nombre;
	}
	
	public void setEdad (int edad) {
		this.edad = edad;
	}
	
	public void setFechaNac (LocalDate fechaNac) {
		this.fechaNacimiento = fechaNac;
	}
	
	public void setGenero (String genero) {
		this.genero = genero;
	}
	
	public void setAltura (int altura) {
		this.altura = altura;
	}
	
	public void setPeso (int peso) {
		this.peso = peso;
	}
	
	public String toString () {
		return "Persona: " +
				"dni: " +dni+
				"nombre: "+nombre+
				"edad: "+edad+
				"fecha de nacimiento: "+fechaNacimiento+
				"genero: " +genero+
				"peso: "+peso+
				"altura: "+altura+
				"indice de masa corporal: "+masaCorporal()+
				"esta en forma?: " + (enForma()? "si":"no")+
				"es su cumpleaños?: " + (cumpleAnios()? "si":"no")+
				"es mayor de edad?: " + (esMayor()? "si":"no")+
				"puede votar?: "+(puedeVotar()? "si":"no")+
				"su fecha de nacimiento coincide con su edad? :" +(esCoherente()? "si":"no");
	}

}	
