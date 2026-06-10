package TratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public final class Desafio2 {
    public static void main(String[] args) {
        try (Scanner ler = new Scanner(System.in)) {

            double x;

            System.out.print("Digite uma nota: ");
            x = ler.nextDouble();

            if (x < 0 || x > 10) {
                throw new Exception("A nota deve estar entre 0 e 10.");
            }

            if (x >= 6)
                System.out.println("Você está aprovado");

            else if (x >= 4)
                System.out.println("Exame");

            else
                System.out.println("Reprovado");

        } catch (InputMismatchException e) {

            System.out.println("Erro: Digite apenas números.");

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        } finally {

            System.out.println("Programa encerrado.");
        }
    }
}



