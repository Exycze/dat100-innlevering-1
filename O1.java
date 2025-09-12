import java.util.Scanner;

public class O1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Skriv inn bruttoinntekt: ");
        double bruttoInntekt = sc.nextDouble();

        double trinnskatt = beregnTrinnskatt(bruttoInntekt);
        // Bruker %.0f for å runde av
        System.out.printf("Trinnskatt å betale: %.0f kr", trinnskatt);
    }

    public static double beregnTrinnskatt(double bruttoInntekt) {
        double fribelop = 217400;
        double skattbarInntekt = bruttoInntekt - fribelop;

        if (skattbarInntekt <= 0) {
            return 0;
        }

        double skatt = 0;

        // Definer trinn-grenser
        double[] grenser = {
                306050 - fribelop,    // Trinn 1 øvre grense
                697150 - fribelop,    // Trinn 2 øvre grense
                942400 - fribelop,    // Trinn 3 øvre grense
                1410750 - fribelop    // Trinn 4 øvre grense
                // Trinn 5 har ingen øvre grense
        };
        // Definerer satser
        double[] satser = {
                0.017,  // Trinn 1
                0.04,   // Trinn 2
                0.137,  // Trinn 3
                0.167,  // Trinn 4
                0.177   // Trinn 5
        };

        double[] trinnStart = {
                0,                              // Trinn 1 start (etter fribeløp)
                grenser[0],                     // Trinn 2 start
                grenser[1],                     // Trinn 3 start
                grenser[2],                     // Trinn 4 start
                grenser[3]                      // Trinn 5 start
        };

        // Beregner skatt for hvert trinn og ganger med satser
        for (int i = 0; i < satser.length; i++) {
            double start = trinnStart[i];
            double slutt;

            if (i < grenser.length) {
                slutt = grenser[i];
            } else {
                slutt = skattbarInntekt;
            }

            if (skattbarInntekt > start) {
                double inntektsgrunnlag = Math.min(skattbarInntekt, slutt) - start;
                skatt += inntektsgrunnlag * satser[i];
            }
        }
        return skatt;
    }
}