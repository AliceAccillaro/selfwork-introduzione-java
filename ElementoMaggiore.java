public class ElementoMaggiore {

    public static void main(String[] args) {

        int[] numeri = {5, 8, 3, 10, 6};

        int maggiore = numeri[0];

        for (int i = 1; i < numeri.length; i++) {

            if (numeri[i] > maggiore) {
                maggiore = numeri[i];
            }

        }

        System.out.println("Il numero maggiore è: " + maggiore);

    }

}