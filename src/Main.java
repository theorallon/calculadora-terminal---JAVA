import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start();


        Scanner scanner = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        System.out.println("Digite o primeiro número: ");
        double numero1 = scanner.nextDouble();

        System.out.println("Digite o segundo número: ");
        double numero2 = scanner.nextDouble();

        System.out.println("Escolha uma operação(+, -, *, /): ");
        String opcao = scanner.next();

        double resultado;

        switch (opcao) {
            case "+":
                resultado = calc.soma(numero1, numero2);
                break;
            case "-":
                resultado = calc.subtracao(numero1, numero2);
                break;
            case "*":
                resultado = calc.multiplicacao(numero1, numero2);
                break;
            case "/":
                resultado = calc.divisao(numero1, numero2);
                break;
        
            default:
                System.out.println("Operação inválida!");
                return;
        }

        System.out.println("\nResultado: " + resultado);
    }
}
