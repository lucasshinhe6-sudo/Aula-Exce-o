package TratamentoExcecao;

import java.util.Scanner;

public class Exemplo1 {
    public static void main(String[] args) {
        int a, b, c;
        Scanner ler = new Scanner(System.in);
        a = 10;
        System.out.println("digite um númerador: ");
        b = ler.nextInt();
        try {
            c = a / b;
            System.out.println("Valor de c: " + c);
        } catch (ArithmeticException erro) {
            System.out.println("Não existe divisão por zero");
        }

    }
}

