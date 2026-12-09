import java.util.concurrent.ThreadLocalRandom;


class Wasserspender {
    static double fuellstandBisher = 0;
    static boolean wasserhahnOffen = false;
    static double hoehenZunahmeProSekunde = ThreadLocalRandom.current().nextDouble(0.3, 0.7);
    static long startZeit = 0;

    public static void main(String[] args) {
        System.out.println("Wasserstand - Zunahme pro Sekunde: " + hoehenZunahmeProSekunde);
        fuelle8cm();
    }

    static void wasserAn() {
        if (wasserhahnOffen) {
            System.out.println("Der Wasserhahn war schon an. Er bleibt an.");
        } else {
            wasserhahnOffen = true;
            System.out.println("Der Wasserhahn ist jetzt offen, es läuft Wasser heraus.");
            startZeit = System.currentTimeMillis();
        }
    }

    static void wasserAus() {
        if (!wasserhahnOffen) {
            System.out.println("Der Wasserhahn war schon aus. Er bleibt aus.");
        } else {
            fuellstandBisher = fuellstand();
            wasserhahnOffen = false;
            startZeit = 0;
            System.out.println("Der Wasserhahn ist jetzt zu.");
        }
    }

    /**
     *
     * @return fuellStand() misst, wie hoch das Wasser unter dem Wasserhahn steht. Der Wert ist in cm.
     */
    static double fuellstand() {
        if (wasserhahnOffen) {
            long wasserlaufZeit = System.currentTimeMillis() - startZeit;
            double letzteFuellung = (wasserlaufZeit / 1000.0) * hoehenZunahmeProSekunde;
            return fuellstandBisher + letzteFuellung;
        }
        return fuellstandBisher;
    }

    static void warte(int millisekunden) {
        try {
            Thread.sleep(millisekunden);
        } catch (InterruptedException e) {
            System.err.println("Interrupted while sleeping");
            e.printStackTrace();
            System.exit(1);
        }
    }

    static void fuelle8cm() {
        warte(100);

        if (fuellstand() <= 8.0d) {
            if (fuellstand() < 0.0001d) {
                wasserAn();
            }

            fuelle8cm();
        } else {
            wasserAus();
            System.out.printf("Füllstand: %.2fcm\n", fuellstand());
        }
    }
}