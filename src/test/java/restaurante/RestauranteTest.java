package restaurante;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestauranteTest {

    Mesa mesa;

    @BeforeEach
    void setUp() {
        mesa = new Mesa(7, 4);
        mesa.adicionarPedido(150.0);
        mesa.adicionarPedido(50.0);
    }

    @Test
    void deveCalcularContaSoComServico() {
        Restaurante restaurante = new Restaurante("consumo * 1.1");
        assertEquals(220.0, restaurante.calcularConta(mesa), 0.001);
    }

    @Test
    void deveCalcularContaComCouvertEServico() {
        Restaurante restaurante = new Restaurante("pessoas * 12 + consumo * 1.1");
        assertEquals(272.8, restaurante.calcularConta(mesa), 0.001);
    }

    @Test
    void deveCalcularValorPorPessoa() {
        Restaurante restaurante = new Restaurante("pessoas * 12 + consumo * 1.1 / pessoas");
        assertEquals(68.2, restaurante.calcularConta(mesa), 0.001);
    }

    @Test
    void deveCobrarSoCouvertDeMesaSemPedido() {
        Restaurante restaurante = new Restaurante("pessoas * 12 + consumo * 1.1");
        Mesa mesaVazia = new Mesa(3, 2);
        assertEquals(26.4, restaurante.calcularConta(mesaVazia), 0.001);
    }

    @Test
    void deveCalcularDiferenteEmCadaRestaurante() {
        Restaurante bar = new Restaurante("consumo");
        Restaurante churrascaria = new Restaurante("pessoas * 25 + consumo * 1.1");
        assertEquals(200.0, bar.calcularConta(mesa));
        assertEquals(330.0, churrascaria.calcularConta(mesa), 0.001);
    }

    @Test
    void deveUsarFormulaNova() {
        Restaurante restaurante = new Restaurante("pessoas * 12 + consumo * 1.1");
        restaurante.setFormula("consumo * 0.9");
        assertEquals(180.0, restaurante.calcularConta(mesa), 0.001);
    }

    @Test
    void deveRetornarExcecaoFormulaComNomeErrado() {
        try {
            Restaurante restaurante = new Restaurante("pessoa * 12 + consumo");
            restaurante.calcularConta(mesa);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoFormulaIncompleta() {
        try {
            Restaurante restaurante = new Restaurante("consumo * 1.1 +");
            restaurante.calcularConta(mesa);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }
}
