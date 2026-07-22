import java.util.Scanner;

public class SommaArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Quanti numeri vuoi inserire? ");
        int dimensione = scanner.nextInt();

        int[] numeri = new int[dimensione];

        for (int i = 0; i < numeri.length; i++) {
            System.out.print("Inserisci il numero " + (i + 1) + ": ");
            numeri[i] = scanner.nextInt();
        }

        int somma = 0;

        for (int i = 0; i < numeri.length; i++) {
            somma += numeri[i];
        }

        System.out.println("La somma è: " + somma);

        scanner.close();

    }

}