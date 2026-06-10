package TratamentoExcecao;

import java.util.Scanner;

public class Exemplo2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int a, b;

        System.out.println("informe o primeiro valor: ");
        a = ler.nextInt();

        System.out.println("informe o segundo valor: ");
        b = ler.nextInt();
        try {
            System.out.println("Resultados");
            System.out.println("Soma: " + (a + b));
            System.out.println("Subtração: " + (a - b));
            System.out.println("Multiplicação: " + (a * b));
            System.out.println("Divisão inteira: " + (a % b));
            System.out.println("Divisão exata: " + ((double) a / b));
        } catch (ArithmeticException error) {
            System.out.println("não resulta em um número inteiro");
            ler.close();
        }
    }
}