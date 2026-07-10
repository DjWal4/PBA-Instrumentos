package ar.edu.inlam.dominio;

import java.util.Comparator;

public class ComparatorPorPrecioAsd implements Comparator<Instrumento> {

	@Override
	public int compare(Instrumento o1, Instrumento o2) {
		return o1.calcularPrecioFinalDeVenta().compareTo(o2.calcularPrecioFinalDeVenta());
	}

}
