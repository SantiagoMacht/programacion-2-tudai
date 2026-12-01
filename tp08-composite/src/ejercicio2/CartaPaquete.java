package ejercicio2;

public class CartaPaquete extends Envio{
	private String destino;
	private String destinatario;
	private String remitente;
	private String retiro;
	private double peso;
	
	public CartaPaquete (String destino, String destinatario, String remitente, String retiro, double peso) {
		this.destino = destino;
		this.destinatario = destinatario;
		this.remitente = remitente;
		this.retiro = retiro;
		this.peso = peso;
	}

	@Override
	public double getPeso() {
		return peso;
	}
	
	public String getDestinatario() {
		return destinatario;
	}

	public String getRemitente() {
		return remitente;
	}

	public String getRetiro() {
		return retiro;
	}

	@Override
	public String getDestino() {
		return destino;
	}
	
	
}
