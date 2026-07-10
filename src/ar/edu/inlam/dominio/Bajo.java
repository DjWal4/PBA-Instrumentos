package ar.edu.inlam.dominio;

public class Bajo extends Instrumento {

	public Bajo(SelecionarMarcar marca, String modelo, String numeroDeSerie, Double precioBase) {
		super(marca, modelo, numeroDeSerie, precioBase);
		// TODO Auto-generated constructor stub
	}

	@Override
	public Double calcularPrecioFinalDeVenta() {
		return super.getPrecioBase() + 20000 + (super.getPrecioBase() * 0.10);
	}

}
