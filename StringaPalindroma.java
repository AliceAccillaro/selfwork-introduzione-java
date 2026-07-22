public class StringaPalindroma {

    public static void main(String[] args) {

        String parola = "anna";

        String invertita = "";

        for (int i = parola.length() - 1; i >= 0; i--) {
            invertita += parola.charAt(i);
        }

        if (parola.equals(invertita)) {
            System.out.println("La parola è palindroma.");
        } else {
            System.out.println("La parola non è palindroma.");
        }

    }

}