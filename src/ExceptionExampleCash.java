import java.lang.IllegalArgumentException;


class ExceptionExampleCash {
    private static void cashPayment(Double amountDue, Double amountAvailable) throws IllegalArgumentException {
        if (amountDue < 0) {
            throw new IllegalArgumentException("Expected Non-Negative number in parameter amountDue.");
        } else if ((amountDue > 0) && (amountDue > amountAvailable)) {
            throw new IllegalArgumentException("Expected parameter amountAvailable to be above amountDue.");
        }
    }

    private static void testPaymentMethod(Double amountDue, Double amountAvailable) {
        try {
            cashPayment(amountDue, amountAvailable);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Double due = 14.99;
        Double available = 15.0;

        testPaymentMethod(due, available);
    }
}
