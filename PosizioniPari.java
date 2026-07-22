public class PosizioniPari {

    public static void main(String[] args) {

        int[] numeri = {5, 8, 3, 10, 6};

        for (int i = 0; i < numeri.length; i++) {

            if (i % 2 == 0) {
                System.out.println(numeri[i]);
            }

        }

    }

}