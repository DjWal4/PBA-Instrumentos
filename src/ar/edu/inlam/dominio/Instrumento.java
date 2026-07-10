package ar.edu.inlam.dominio;

import java.util.Objects;

public abstract class Instrumento implements Comparable<Instrumento> {

	protected SelecionarMarcar marca;
	protected String modelo;
	protected String numeroDeSerie;
	protected Double precioBase;
	protected Double monto;

	public Instrumento(SelecionarMarcar marca, String modelo, String numeroDeSerie, Double precioBase) {
		
		this.marca = marca;
		this.modelo = modelo;
		this.numeroDeSerie = numeroDeSerie;
		this.precioBase = precioBase;
		this.monto = calcularPrecioFinalDeVenta();
	}

	public SelecionarMarcar getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	public String getNumeroDeSerie() {
		return numeroDeSerie;
	}

	public Double getPrecioBase() {
		return precioBase;
	}
	

	public abstract Double calcularPrecioFinalDeVenta();

	@Override
	public int compareTo(Instrumento o) {
		
		if(this.getNumeroDeSerie().equals(o.getNumeroDeSerie())) {
			return 0;
		}
		int compararPrecio = o.calcularPrecioFinalDeVenta().compareTo(this.calcularPrecioFinalDeVenta());
		if(compararPrecio != 0) {
			return compararPrecio;
		}
		return this.numeroDeSerie.compareTo(o.getNumeroDeSerie());
	}

}