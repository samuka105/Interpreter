package restaurante;

public class Restaurante {

    // exemplo: "pessoas * 12 + consumo * 1.1" (couvert de 12 por pessoa e 10% de servico)
    private String formula;

    public Restaurante(String formula) {
        this.formula = formula;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public double calcularConta(Mesa mesa) {
        String expressao;
        expressao = formula.replace("pessoas", String.valueOf(mesa.getPessoas()));
        expressao = expressao.replace("consumo", Double.toString(mesa.getConsumo()));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
