import java.util.Scanner;

public class CalculadoraIntermediaria {

    public static double somar(double a, double b) {
        return a + b;
    }

    public static double subtrair(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: divisão por zero!");
            return 0;
        }
        return a / b;
    }

    public static double potencia(double a, double b) {
        return Math.pow(a, b);
    }

    public static double raizQuadrada(double a) {
        if (a < 0) {
            System.out.println("Erro: número negativo!");
            return 0;
        }
        return Math.sqrt(a);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Potência");
            System.out.println("6 - Raiz Quadrada");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = input.nextInt();

            if (opcao >= 1 && opcao <= 5) {
                System.out.print("Digite o primeiro número: ");
                double num1 = input.nextDouble();

                System.out.print("Digite o segundo número: ");
                double num2 = input.nextDouble();

                double resultado = 0;

                switch (opcao) {
                    case 1:
                        resultado = somar(num1, num2);
                        break;
                    case 2:
                        resultado = subtrair(num1, num2);
                        break;
                    case 3:
                        resultado = multiplicar(num1, num2);
                        break;
                    case 4:
                        resultado = dividir(num1, num2);
                        break;
                    case 5:
                        resultado = potencia(num1, num2);
                        break;
                }

                System.out.printf("Resultado: %.2f\n", resultado);

            } else if (opcao == 6) {
                System.out.print("Digite um número: ");
                double num = input.nextDouble();

                double resultado = raizQuadrada(num);
                System.out.printf("Resultado: %.2f\n", resultado);

            } else if (opcao != 0) {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        System.out.println("Calculadora encerrada.");
        input.close();
    }
}
