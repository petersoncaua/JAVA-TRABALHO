package desconto;

public class CalculadoraDesconto {

    public double calcular(double valor, Desconto desconto) {
        return desconto.calcular(valor);
    }
}
