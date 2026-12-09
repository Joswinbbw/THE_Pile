import java.text.ParseException;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;
import java.lang.RuntimeException;


class LocaleNumberString {
    private static final Scanner input = new Scanner(System.in);

    private static double getNumberFromString(Locale locale, String stringNumber) throws ParseException {
        NumberFormat nf = NumberFormat.getInstance(locale);
        return nf.parse(stringNumber).doubleValue();
    }

    private static double getNumber(Locale locale, String number) throws RuntimeException {
        try {
            return getNumberFromString(locale, number);
        } catch (ParseException pe) {
            throw new RuntimeException(pe);
        }

    }

    public static void main(String[] args) {
        String sampleNumber = "a23,67";
        Locale sampleLocale = Locale.GERMAN;

        boolean done = false;

        do {
            try {
                double result = getNumber(sampleLocale, sampleNumber);
                System.out.println(result);

                done = true;
            } catch (RuntimeException re)  {
                System.err.println(re.getMessage());
                System.out.println("Enter a correct number:");

                sampleNumber = input.nextLine();
            }
        } while (!done);
    }
}
