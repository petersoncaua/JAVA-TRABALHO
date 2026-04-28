package desconto;

public class Main {
    static void main(String[] args) {

        CalculadoraDesconto calc = new CalculadoraDesconto();
        double valor = 100;

        System.out.println("Cliente comum: " + calc.calcular(valor, new DescontoComum()));

        System.out.println("Cliente vip: " + calc.calcular(valor, new DescontoVIP()));

        System.out.println("Black Friday: " + calc.calcular(valor, new DescontoBlackFriday()));
    }
}
