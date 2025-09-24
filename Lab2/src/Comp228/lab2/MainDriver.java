package Comp228.lab2;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.text.NumberFormat;
import java.util.Locale;

public class MainDriver {
    public static void main(String[] args) {
        NumberFormat money = NumberFormat.getCurrencyInstance(Locale.CANADA);
        SecureRandom rand = new SecureRandom();

        Interest i1 = new Interest(1000, 5.0, 1, 3);
        Interest i2 = new Interest(5000, 3.5, 12, 5);
        Interest i3 = new Interest(1000 + rand.nextInt(4000), 2.0 + rand.nextDouble() * 6.0, 1 + rand.nextInt(12), 1 + rand.nextInt(10));
        Interest i4 = new Interest(2000 + rand.nextInt(8000), 3.0 + rand.nextDouble() * 5.0, 1 + rand.nextInt(4), 2 + rand.nextInt(8));
        Interest i5 = new Interest(500 + rand.nextInt(2000), 1.0 + rand.nextDouble() * 9.0, 1 + rand.nextInt(6), 1 + rand.nextInt(5));

        Interest[] cases = { i1, i2, i3, i4, i5 };

        for (int idx = 0; idx < cases.length; idx++) {
            Interest it = cases[idx];
            BigDecimal si = it.calculateSimpleInterest();
            BigDecimal ci = it.calculateCompoundInterest();
            BigDecimal totalSI = it.getPrincipal().add(si);
            BigDecimal totalCI = it.getPrincipal().add(ci);

            System.out.println("\nCase " + (idx + 1) + " -> " + it);
            System.out.println("Principal: " + money.format(it.getPrincipal()));
            System.out.println("Simple Interest: " + money.format(si) + " | Total: " + money.format(totalSI));
            System.out.println("Compound Interest: " + money.format(ci) + " | Total: " + money.format(totalCI));
        }
    }
}
