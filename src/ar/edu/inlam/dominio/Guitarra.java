package ar.edu.inlam.dominio;

public class Guitarra extends Instrumento {

	public Guitarra(SelecionarMarcar marca, String modelo, String numeroDeSerie, Double precioBase) {
		super(marca, modelo, numeroDeSerie, precioBase);
	}

	@Override
	public Double calcularPrecioFinalDeVenta() {
		return super.getPrecioBase() * 1.5;
	}

}
