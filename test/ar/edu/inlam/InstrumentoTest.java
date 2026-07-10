package ar.edu.inlam;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.inlam.dominio.Bajo;
import ar.edu.inlam.dominio.Bateria;
import ar.edu.inlam.dominio.Guitarra;
import ar.edu.inlam.dominio.Instrumento;
import ar.edu.inlam.dominio.SelecionarMarcar;
import ar.edu.inlam.dominio.Venta;
import ar.edu.inlam.exception.InstrumentoDuplicadoException;
import ar.edu.inlam.exception.NumeroDeSerieDifAOcho;
import ar.edu.inlam.exception.PrecioBaseInvalidoException;

public class InstrumentoTest {
	private Venta venta;
	private Instrumento guitarra;
	private Instrumento bajo;
	private Instrumento bajo2;
	private Instrumento bajo3;
	private Instrumento bajoPrecioBajo;
	private Instrumento bateria;
	private Instrumento bateria2;
	private Instrumento bateria3;
	private Instrumento bateriaSerieRepetida;

	@BeforeEach
	public void init() {
		this.venta = new Venta();
		this.guitarra = new Guitarra(SelecionarMarcar.YAMADA, "Guitarra", "12345678", 500000.0);
		this.bajo = new Bajo(SelecionarMarcar.FENDER, "Bajo", "87654321", 300000.0);
		this.bajo2 = new Bajo(SelecionarMarcar.FENDER, "Bajo2", "85654321", 400000.0);
		this.bajo3 = new Bajo(SelecionarMarcar.FENDER, "Bajo3", "84654321", 200000.0);
		this.bajoPrecioBajo = new Bajo(SelecionarMarcar.YAMADA, "BajoPrecioBajo", "87653321", -300000.0);
		this.bateria = new Bateria(SelecionarMarcar.YAMADA, "Bateria", "12344321", 450000.0);
		this.bateria2 = new Bateria(SelecionarMarcar.FENDER, "Bateria2", "12354321", 550000.0);
		this.bateria3 = new Bateria(SelecionarMarcar.YAMADA, "Bateria3", "12364321", 250000.0);
		this.bateriaSerieRepetida = new Bateria(SelecionarMarcar.FENDER, "BateriaSerieReoetida", "12344321", 430000.0);
	}

	@Test
	public void deberiaPermitirseElRegistroDeUnaGuitarra() 
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		this.venta.agregarInstrumento(this.guitarra);
		assertTrue(venta.existeInstrumento(this.guitarra));
		assertTrue(this.venta.getInstrumento().contains(guitarra));
		
	}

	@Test
	public void noDeberiaPermitirseElRegistroDeUnBajoConPrecioBaseInvalido()
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		assertThrows(PrecioBaseInvalidoException.class, () -> this.venta.agregarInstrumento(this.bajoPrecioBajo));
		
	}
	
	@Test
	public void noDeberiaPermitirseElRegistroDeUnaBateriaEnUnaVentaConElMismoNumeroDeSerie()
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		this.venta.agregarInstrumento(this.bateria);
		assertThrows(InstrumentoDuplicadoException.class, () -> this.venta.agregarInstrumento(bateriaSerieRepetida));
	}
	
	@Test
	public void deberiaPermitirseRegistrarUnaVentaConUnaGuitarraUnaBateriaYUnBajo() 
		throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
			
		this.venta.agregarInstrumento(this.guitarra);
		this.venta.agregarInstrumento(this.bateria);
		this.venta.agregarInstrumento(this.bajo);
		
		assertTrue(venta.existeInstrumento(this.guitarra));
		assertTrue(this.venta.getInstrumento().contains(guitarra));
		assertTrue(venta.existeInstrumento(this.bateria));
		assertTrue(this.venta.getInstrumento().contains(bateria));
		assertTrue(venta.existeInstrumento(this.bajo));
		assertTrue(this.venta.getInstrumento().contains(bajo));
		
	}
	
	@Test
	public void deberiaPoderCalcularseElPrecioFinalDeUnaBateria() 
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		this.venta.agregarInstrumento(this.bateria);
		assertEquals(585000.0, this.venta.getMontoFinal());
		
	}
	
	@Test
	public void deberiaPoderCalcularseElPrecioFinalDeUnaVentaConUnaGuitarraYUnBajo()
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		this.venta.agregarInstrumento(this.guitarra);
		this.venta.agregarInstrumento(this.bajo);
		assertEquals(1100000.0, this.venta.getMontoFinal());
		
	}
	
	@Test
	public void deberiaPoderObtenerseUnaColeccionDeTodosLosInstrumentosOrdenadosPorPrecioFinalDescendente()
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		this.venta.agregarInstrumento(this.bajo);
		this.venta.agregarInstrumento(this.bateria);
		this.venta.agregarInstrumento(this.guitarra);
	
		Iterator<Instrumento> it = this.venta.getInstrumento().iterator();
		assertEquals(this.guitarra, it.next());
		assertEquals(this.bateria, it.next());
		assertEquals(this.bajo, it.next());
		
	}
	
	@Test
	public void deberiaPoderObtenerseUnaColeccionDeBateriasOrdenadasPorPercioFinalAscendente() 
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		this.venta.agregarInstrumento(this.bateria3);
		this.venta.agregarInstrumento(this.bajo);
		this.venta.agregarInstrumento(this.bateria);
		this.venta.agregarInstrumento(this.guitarra);
		this.venta.agregarInstrumento(this.bateria2);
		
		Iterator<Instrumento> it = this.venta.obtenerBateriasPorPrecioAsd().iterator();
		assertEquals(this.bateria3.getNumeroDeSerie(), it.next().getNumeroDeSerie());
		assertEquals(this.bateria.getNumeroDeSerie(), it.next().getNumeroDeSerie());
		assertEquals(this.bateria2.getNumeroDeSerie(), it.next().getNumeroDeSerie());
	}
	
	@Test
	public void DeberiaPoderObtenerseUnReporteDeTodasLasVentasQueIncluyanBajosDondeLaClaveSeaLaVentaYElValorSeaElPrecioFinal()
			throws InstrumentoDuplicadoException , NumeroDeSerieDifAOcho, PrecioBaseInvalidoException{
		
		this.venta.agregarInstrumento(this.bateria3);
		this.venta.agregarInstrumento(this.bajo);
		this.venta.agregarInstrumento(this.bateria);
		this.venta.agregarInstrumento(this.guitarra);
		this.venta.agregarInstrumento(this.bateria2);
		this.venta.agregarInstrumento(this.bajo3);
		this.venta.agregarInstrumento(this.bajo2);
		
		assertEquals(3, this.venta.obtenerReporteVentasConBajos().size());
		
	}
	
}
