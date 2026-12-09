import java.text.ParseException;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;


class ExceptionExampleLocale {
    private static double getNumberFromString(Locale locale, String stringNumber) throws ParseException {
        NumberFormat nf = NumberFormat.getInstance(locale);
        return nf.parse(stringNumber).doubleValue();
    }

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        double result = 0.0d;
        boolean successful = true;

        String sampleNumber = "23asd213";
        Locale sampleLocale = Locale.GERMAN;

        do {
            try {
                result = getNumberFromString(sampleLocale, sampleNumber);
            } catch (ParseException e) {
                successful = false;
                System.out.println("Renter a correct number:");
                sampleNumber = input.nextLine();
                System.err.println(e.getMessage());
            }
        } while (successful);

        System.out.println(result);
    }
}
