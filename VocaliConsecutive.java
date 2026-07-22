public class VocaliConsecutive {

    public static void main(String[] args) {

        String parola = "cooperare";

        boolean trovate = false;

        for (int i = 0; i < parola.length() - 1; i++) {

            char prima = parola.charAt(i);
            char seconda = parola.charAt(i + 1);

            if (isVocale(prima) && isVocale(seconda)) {
                trovate = true;
                break;
            }

        }

        if (trovate) {
            System.out.println("Sono presenti due vocali consecutive.");
        } else {
            System.out.println("Non ci sono due vocali consecutive.");
        }

    }

    public static boolean isVocale(char c) {

        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';

    }

}