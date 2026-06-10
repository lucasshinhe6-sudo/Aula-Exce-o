package TratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Desafio1 {
    public static void main(String[] args) {
        try (Scanner ler = new Scanner(System.in)) {
            int a, b;

            System.out.print("Informe o primeiro valor: ");
            a = ler.nextInt();

            System.out.print("Informe o segundo valor: ");
            b = ler.nextInt();

            System.out.println("Resultados");
            System.out.println("Soma: " + (a + b));
            System.out.println("Subtração: " + (a - b));
            System.out.println("Multiplicação: " + (a * b));

            if (b == 0) {
                throw new ArithmeticException("Não é possível dividir por zero.");
            }
            try {
                System.out.println("Divisão inteira: " + (a / b));
                System.out.println("Resto da divisão: " + (a % b));
                System.out.println("Divisão exata: " + ((double) a / b));
            } catch (ArithmeticException e) {
                System.out.println("Não é possível dividir por zero");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Digite apenas números inteiros.");

        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado.");

        } finally {
            System.out.println("Programa encerrado.");
        }
    }
}


