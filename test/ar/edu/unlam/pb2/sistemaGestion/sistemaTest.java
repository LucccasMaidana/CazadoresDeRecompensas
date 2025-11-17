package ar.edu.unlam.pb2.sistemaGestion;

import static org.junit.Assert.*;

import org.junit.Test;

public class sistemaTest {

	@Test
	public void seCreaUnTipoDeCazador() {
		Cazador urb = new CazadorUrbano();
		Cazador rur = new CazadorRural();
		Cazador sig = new CazadorSigiloso();

		assertNotNull(urb);
		assertNotNull(rur);
		assertNotNull(sig);
	}
	
	@Test
	public void seCreaUnaClaseProfugo() {
		Profugo pro = new Profugo();
		
		assertNotNull(pro);
	}

}
