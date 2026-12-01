package ejercicio2;

public class Computadora extends Elemento {
	private double velocidadCPU;
	private double memoriaDisponible;
	
	public Computadora(double cpu, double memoria) {
		this.velocidadCPU = cpu;
		this.memoriaDisponible = memoria;
	}

	public double getVelocidadCPU() {
		return velocidadCPU;
	}

	public void setVelocidadCPU(double velocidadCPU) {
		this.velocidadCPU = velocidadCPU;
	}

	public double getMemoriaDisponible() {
		return memoriaDisponible;
	}

	public void setMemoriaDisponible(double memoriaDisponible) {
		this.memoriaDisponible = memoriaDisponible;
	}

	@Override
	public boolean esMayor(Elemento otroElemento) {
		Computadora otraPC = (Computadora) otroElemento;
		return this.getVelocidadCPU() > otraPC.getVelocidadCPU();
	}
	
	
}
