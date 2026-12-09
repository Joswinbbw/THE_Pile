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
        double result = 0.0d;

        String sampleNumber = "23,213";
        Locale sampleLocale = Locale.GERMAN;

        try {
            result = getNumberFromString(sampleLocale, sampleNumber);
        } catch (ParseException e) {
            System.err.println(e.getMessage());
        }

        System.out.println(result);
    }
}
