package restaurante;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MesaTest {

    @Test
    void deveSomarPedidos() {
        Mesa mesa = new Mesa(1, 2);
        mesa.adicionarPedido(32.9);
        mesa.adicionarPedido(12.0);
        assertEquals(44.9, mesa.getConsumo(), 0.001);
    }

    @Test
    void deveComecarSemConsumo() {
        Mesa mesa = new Mesa(1, 2);
        assertEquals(0.0, mesa.getConsumo());
    }

    @Test
    void deveRetornarExcecaoPedidoSemValor() {
        try {
            Mesa mesa = new Mesa(1, 2);
            mesa.adicionarPedido(0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Valor inválido", e.getMessage());
        }
    }
}
