package ar.edu.inlam.dominio;

public class Bateria extends Instrumento {

	public Bateria(SelecionarMarcar marca, String modelo, String numeroDeSerie, Double precioBase) {
		super(marca, modelo, numeroDeSerie, precioBase) ;
		// TODO Auto-generated constructor stub
	}

	@Override
	public Double calcularPrecioFinalDeVenta() {
		return super.getPrecioBase() + (super.getPrecioBase() * 0.30);
	}

}
