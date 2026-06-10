package TratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Desafio6 {
    public static void main(String[] args) {

        try (Scanner ler = new Scanner(System.in)) {
            int[] a = new int[2];
            int[] b = new int[2];
            int[] c = new int[4];

            for (int i = 0; i < 2; i++) {
                System.out.println("Informe o " + i + "º valor: ");
                a[i] = ler.nextInt();
            }

            for (int i = 0; i < 2; i++) {
                System.out.println("Informe o " + i + "º valor: ");
                b[i] = ler.nextInt();
            }

            for (int i = 0; i < 2; i++) {
                c[i] = a[i];
                c[i + 2] = b[i];
            }

            for (int i = 0; i < 4; i++) {
                System.out.println("Informe o " + i + "º valor: " + c[i]);
            }
        } catch (InputMismatchException e) {
            System.out.println("Digite apenas números inteiros");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro repentino" + e.getMessage());
        } finally {
            System.out.println("Scanner encerrado");

        }

        }
    }

