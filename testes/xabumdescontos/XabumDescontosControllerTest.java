package xabumdescontos;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class XabumDescontosControllerTest {
	
	private XabumDescontosController xdc;
	
	@BeforeEach
	void prepara() {
		this.xdc = new XabumDescontosController();
	}
	
	@Test
	void testAplicaCupomFreteGratis() {
		Compra compra = new Compra(1, "cpf", 100, 50);
		
		xdc.adicionaUsuario("Anderson", "cpf");
		xdc.criaCupomFreteGratis();
		xdc.addCupomUsuario("cpf", 0);
		xdc.aplicarDescontoCompra(compra, 0);
		
		assertTrue(0 == compra.getFrete());
	}

	@Test
	void testAplicaCupomDescontoFixo() {
		Compra compra = new Compra(1, "cpf", 100, 50);
		
		xdc.adicionaUsuario("Anderson", "cpf");
		xdc.criaCupomDescontoFixo(0.50, 1);
		xdc.addCupomUsuario("cpf", 0);
		xdc.aplicarDescontoCompra(compra, 0);
		
		assertTrue(50 == compra.getValorTotal());
	}
	
	@Test
	void testAplicaCupomDescontoProgressivo() {
		Compra compra = new Compra(1, "cpf", 100, 50);
		
		xdc.adicionaUsuario("Anderson", "cpf");
		xdc.criaCupomDescontoProgressivo();
		xdc.addCupomUsuario("cpf", 0);
		xdc.aplicarDescontoCompra(compra, 0);
		
		assertTrue(99 == compra.getValorTotal());
	}
}
