package restaurante;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpretadorExpressaoTest {

    @Test
    void deveSomarCouvertEConsumo() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("48 + 200");
        assertEquals(248.0, interpretador.interpretar());
    }

    @Test
    void deveSubtrairDesconto() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("180.5 - 30");
        assertEquals(150.5, interpretador.interpretar());
    }

    @Test
    void deveCalcularTaxaDeServico() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("250 * 1.1");
        assertEquals(275.0, interpretador.interpretar(), 0.001);
    }

    @Test
    void deveDividirEntrePessoas() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("275 / 5");
        assertEquals(55.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularDaEsquerdaParaDireita() {
        // nao tem precedencia: primeiro 4 + 2, depois * 10
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("4 + 2 * 10");
        assertEquals(60.0, interpretador.interpretar());
    }

    @Test
    void deveAceitarSoUmNumero() {
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("89.9");
        assertEquals(89.9, interpretador.interpretar());
    }

    @Test
    void deveRetornarExcecaoOperadorInvalido() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("200 % 10");
            interpretador.interpretar();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoComPalavraNaExpressao() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("consumo * 1.1");
            interpretador.interpretar();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoSemSegundoNumero() {
        try {
            InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas("200 *");
            interpretador.interpretar();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }
}
