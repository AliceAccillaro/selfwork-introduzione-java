public class MediaPariDispari {

    public static void main(String[] args) {

        int[] numeri = {5, 8, 3, 10, 6};

        int somma = 0;
        int sommaPari = 0;
        int sommaDispari = 0;

        int contaPari = 0;
        int contaDispari = 0;

        for (int i = 0; i < numeri.length; i++) {

            somma += numeri[i];

            if (numeri[i] % 2 == 0) {
                sommaPari += numeri[i];
                contaPari++;
            } else {
                sommaDispari += numeri[i];
                contaDispari++;
            }
        }

        double media = (double) somma / numeri.length;
        double mediaPari = (double) sommaPari / contaPari;
        double mediaDispari = (double) sommaDispari / contaDispari;

        System.out.println("Media totale: " + media);
        System.out.println("Media pari: " + mediaPari);
        System.out.println("Media dispari: " + mediaDispari);

    }
}