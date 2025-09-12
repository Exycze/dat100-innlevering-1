import java.util.Scanner;

public class O2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] grenser = {0, 40, 50, 60, 80, 90, 101};
        char[] karakter = {'F', 'E', 'D', 'C', 'B', 'A'};

        for (int studenter = 1; studenter <= 10; studenter++) { // oppgave b
            System.out.print("Skriv inn antall poengsum: ");
            int poeng = sc.nextInt();

            if  (poeng < 0 || poeng > 100) {
                System.out.println("Ikke gyldig poengsum, må vere mellom 0 og 100.");
                studenter--; // oppgave c
            }
            Character result = null;

            for (int i = 0; i < grenser.length - 1; i++) {

                int min = grenser[i];
                int max = grenser[i + 1];

                if (poeng >= min && poeng < max) {
                    result = karakter[i];
                    break;
                }
            }
            if (result != null) {
                System.out.println("Letter: " + result);
            }
        }
        sc.close();
    }
}