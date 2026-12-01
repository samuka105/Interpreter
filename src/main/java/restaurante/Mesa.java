package restaurante;

public class Mesa {

    private int numero;
    private int pessoas;
    private double consumo;

    public Mesa(int numero, int pessoas) {
        this.numero = numero;
        this.pessoas = pessoas;
    }

    public void adicionarPedido(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        this.consumo += valor;
    }

    public int getNumero() {
        return numero;
    }

    public int getPessoas() {
        return pessoas;
    }

    public double getConsumo() {
        return consumo;
    }
}
