package TratamentoExcecao;

import java.util.ArrayList;
import java.util.Scanner;

public class DesafioArray {
    public static void main(String[] args) {
       Scanner ler = new Scanner(System.in);

       ArrayList<String> nomes = new ArrayList<>();

        nomes.add("Alice");
        nomes.add("Bob");
        nomes.add("Charlie");

        try {
            System.out.println("Nome: " + nomes.get(5));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro: índice inexistente na lista.");

        }
    }
}

