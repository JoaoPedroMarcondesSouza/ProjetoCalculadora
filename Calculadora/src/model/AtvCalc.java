package model;
import java.util.ArrayList;

public class AtvCalc {
    private ArrayList<String> historico;

    public AtvCalc() {
        historico = new ArrayList<>();
    }

    public double soma(double a, double b) {
        double resultado = a + b;
        historico.add(a + " + " + b + " = " + resultado);
        return resultado;
    }

    public double subtracao(double a, double b) {
        double resultado = a - b;
        historico.add(a + " - " + b + " = " + resultado);
        return resultado;
    }

    public double multiplicacao(double a, double b) {
        double resultado = a * b;
        historico.add(a + " * " + b + " = " + resultado);
        return resultado;
    }

    public double divisao(double a, double b) {
        if (b == 0) {
            historico.add("Erro: divisão por zero");
            throw new ArithmeticException("Divisão por zero!");
        }
        double resultado = a / b;
        historico.add(a + " / " + b + " = " + resultado);
        return resultado;
    }

    public double resto(double a, double b) {
        double resultado = a % b;
        historico.add(a + " % " + b + " = " + resultado);
        return resultado;
    }

    public long fatorial(int n) {
        if (n < 0) {
            historico.add("Erro: fatorial de número negativo");
            throw new IllegalArgumentException("Fatorial de número negativo não existe.");
        }
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        historico.add(n + "! = " + resultado);
        return resultado;
    }

    public String decParaBinario(int n) {
        String bin = Integer.toBinaryString(n);
        historico.add(n + " em binário = " + bin);
        return bin;
    }

    public String decParaHexadecimal(int n) {
        String hex = Integer.toHexString(n).toUpperCase();
        historico.add(n + " em hexadecimal = " + hex);
        return hex;
    }

    public double percentualSoma(double n, double x) {
        double resultado = n + (n * x / 100);
        historico.add(n + " + " + x + "% = " + resultado);
        return resultado;
    }

    public double percentualSubtracao(double n, double x) {
        double resultado = n - (n * x / 100);
        historico.add(n + " - " + x + "% = " + resultado);
        return resultado;
    }

    public double percentualDe(double x, double n) {
        double resultado = (x / 100) * n;
        historico.add(x + "% de " + n + " = " + resultado);
        return resultado;
    }

    public void mostrarHistorico() {
        System.out.println("\n=== Histórico de Operações ===");
        for (String op : historico) {
            System.out.println(op);
        }
    }
}
