package view;
import java.util.Scanner;
import model.AtvCalc;


public class main {
    public static void main(String[] args) {
        AtvCalc calc = new AtvCalc();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- CALCULADORA ---");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Divisão");
            System.out.println("4 - Multiplicação");
            System.out.println("5 - Resto da divisão");
            System.out.println("6 - Fatorial");
            System.out.println("7 - Decimal para Binário");
            System.out.println("8 - Decimal para Hexadecimal");
            System.out.println("9 - Soma Percentual (N + X%)");
            System.out.println("10 - Subtração Percentual (N - X%)");
            System.out.println("11 - Porcentagem (X% de N)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            double a, b;
            int n;

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.soma(a, b));
                        break;

                    case 2:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.subtracao(a, b));
                        break;

                    case 3:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.divisao(a, b));
                        break;

                    case 4:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.multiplicacao(a, b));
                        break;

                    case 5:
                        System.out.print("Digite o primeiro número: ");
                        a = sc.nextDouble();
                        System.out.print("Digite o segundo número: ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.resto(a, b));
                        break;

                    case 6:
                        System.out.print("Digite um número inteiro: ");
                        n = sc.nextInt();
                        System.out.println("Resultado: " + calc.fatorial(n));
                        break;

                    case 7:
                        System.out.print("Digite um número inteiro: ");
                        n = sc.nextInt();
                        System.out.println("Resultado: " + calc.decParaBinario(n));
                        break;

                    case 8:
                        System.out.print("Digite um número inteiro: ");
                        n = sc.nextInt();
                        System.out.println("Resultado: " + calc.decParaHexadecimal(n));
                        break;

                    case 9:
                        System.out.print("Digite o número (N): ");
                        a = sc.nextDouble();
                        System.out.print("Digite a porcentagem (X): ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.percentualSoma(a, b));
                        break;

                    case 10:
                        System.out.print("Digite o número (N): ");
                        a = sc.nextDouble();
                        System.out.print("Digite a porcentagem (X): ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.percentualSubtracao(a, b));
                        break;

                    case 11:
                        System.out.print("Digite a porcentagem (X): ");
                        a = sc.nextDouble();
                        System.out.print("Digite o número (N): ");
                        b = sc.nextDouble();
                        System.out.println("Resultado: " + calc.percentualDe(a, b));
                        break;

                    case 0:
                        System.out.println("Encerrando...");
                        calc.mostrarHistorico();
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }
}

