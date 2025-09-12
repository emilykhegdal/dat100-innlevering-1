import java.util.Scanner;

public class Trinnskatt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Skriv inn inntekten din: ");
        long inntekt = scanner.nextLong();

        long[] grenser = {217401, 306051, 697151, 942401, 1410751};
        double[] satser = {0.017, 0.04, 0.137, 0.167, 0.177};

        double skatt = 0;

        if (inntekt > grenser[0]) {
            long grunnlag = Math.min(inntekt, grenser[1] - 1) - grenser[0] + 1;
            skatt += grunnlag * satser[0];
        }

        if (inntekt > grenser[1]) {
            long grunnlag = Math.min(inntekt, grenser[2] - 1) - grenser[1] + 1;
            skatt += grunnlag * satser[1];
        }

        if (inntekt > grenser[2]) {
            long grunnlag = Math.min(inntekt, grenser[3] - 1) - grenser[2] + 1;
            skatt += grunnlag * satser[2];
        }

        if (inntekt > grenser[3]) {
            long grunnlag = Math.min(inntekt, grenser[4] - 1) - grenser[3] + 1;
            skatt += grunnlag * satser[3];
        }

        if (inntekt > grenser[4]) {
            long grunnlag = inntekt - grenser[4] + 1;
            skatt += grunnlag * satser[4];
        }

        System.out.println("Trinnskatt: " + skatt);
    }
}

