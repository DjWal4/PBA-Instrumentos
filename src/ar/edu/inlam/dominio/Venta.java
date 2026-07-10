package ar.edu.inlam.dominio;

import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.TreeMap;

import ar.edu.inlam.exception.InstrumentoDuplicadoException;
import ar.edu.inlam.exception.NumeroDeSerieDifAOcho;
import ar.edu.inlam.exception.PrecioBaseInvalidoException;

public class Venta implements Comparable<Venta> {

	private Integer id, proxId = 0;
	private Set<Instrumento> conjuntoDeInstrumentos;
	private Double montoFinal;

	public Venta() {
		this.id = ++proxId;
		this.conjuntoDeInstrumentos = new TreeSet<>();
		this.montoFinal = 0.0;
	}
	

	public Integer getId() {
		return id;
	}
	

	public Double getMontoFinal() {
		for (Instrumento instrumento : conjuntoDeInstrumentos) {
			montoFinal += instrumento.calcularPrecioFinalDeVenta();
		}

		return montoFinal;
	}
	

	public Set<Instrumento> getInstrumento() {
		return conjuntoDeInstrumentos;
	}

	
	public void agregarInstrumento(Instrumento instrumento) 
			throws InstrumentoDuplicadoException, NumeroDeSerieDifAOcho, PrecioBaseInvalidoException {
		
		if(instrumento.getNumeroDeSerie().length() !=8 ) {
			throw new NumeroDeSerieDifAOcho();	
		}if (instrumento.getPrecioBase() <= 0) {
			throw new PrecioBaseInvalidoException("Precio invalido no puede ser cero o negativo");
		}if (!this.conjuntoDeInstrumentos.add(instrumento)) {
			throw new InstrumentoDuplicadoException("El instrumento ya existe");
		}
	}

	
	public Boolean existeInstrumento(Instrumento instruento) {
		Boolean existe = false;
		for (Instrumento instrumento2 : conjuntoDeInstrumentos) {
			if (instrumento2.getNumeroDeSerie().equals(instruento.getNumeroDeSerie())) {
				existe = true;
			}
		}
		return existe;
	}

	
	@Override
	public int compareTo(Venta o) {
		return this.getMontoFinal().compareTo(o.getMontoFinal());
	}


	public Set<Instrumento> obtenerBateriasPorPrecioAsd() {
		Set<Instrumento> bateriasPrecioAsd = new TreeSet<Instrumento>(new ComparatorPorPrecioAsd());
		for (Instrumento instrumento : conjuntoDeInstrumentos) {
			if(instrumento instanceof Bateria) {
				Bateria soloBaterias = (Bateria)instrumento;
				bateriasPrecioAsd.add(soloBaterias);
			}
		}
		return bateriasPrecioAsd;
	}
	
	public Set<Instrumento> obtenerBajos() {
		Set<Instrumento> bajosObtenidos = new TreeSet<Instrumento>();
		for (Instrumento instrumento : conjuntoDeInstrumentos) {
			if(instrumento instanceof Bajo) {
				Bajo soloBaterias = (Bajo)instrumento;
				bajosObtenidos.add(soloBaterias);
			}
		}
		return bajosObtenidos;
	}

	public Map<Instrumento, Double> obtenerReporteVentasConBajos() {
		Map<Instrumento, Double> reporte = new TreeMap<Instrumento, Double>();
		for (Instrumento instrumento : obtenerBajos()) {
			reporte.put(instrumento, this.getMontoFinal());
		}
		
		
		return reporte;
	}


}
