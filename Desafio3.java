package TratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Desafio3 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        try {
            double v1 = 0, v2 = 0, v3 = 0;

            System.out.print("Informe o valor 1: ");
            v1 = ler.nextDouble();

            System.out.print("Informe o valor 2: ");
            v2 = ler.nextDouble();

            System.out.print("Informe o valor 3: ");
            v3 = ler.nextDouble();

            if (v1 == v2 && v1 == v3)
                System.out.print("Todos Iguais");

            else if (v1 > v2 && v1 > v3)
                System.out.print("O 1º Valor é o maior: " + v1);

            else if (v2 > v3)
                System.out.print("O 2º Valor é o maior: " + v2);

            else
                System.out.print("O 3º Valor é o maior: " + v3);
        } catch (InputMismatchException e) {

            System.out.println("Erro: Digite apenas números.");
        }
    }
}