package Comp228.lab2;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class Interest {
    private final BigDecimal principal;
    private final BigDecimal annualRatePercent;
    private final int timesPerYear;
    private final BigDecimal years;

    private static final MathContext MC = new MathContext(20, RoundingMode.HALF_UP);

    public Interest(BigDecimal principal, BigDecimal annualRatePercent, int timesPerYear, BigDecimal years) {
        if (principal.compareTo(BigDecimal.ZERO) <= 0
                || annualRatePercent.compareTo(BigDecimal.ZERO) < 0
                || timesPerYear < 1
                || years.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid input values");
        }
        this.principal = principal;
        this.annualRatePercent = annualRatePercent;
        this.timesPerYear = timesPerYear;
        this.years = years;
    }

    public Interest(double principal, double annualRatePercent, int timesPerYear, double years) {
        this(BigDecimal.valueOf(principal), BigDecimal.valueOf(annualRatePercent), timesPerYear, BigDecimal.valueOf(years));
    }

    public BigDecimal calculateSimpleInterest() {
        BigDecimal rate = annualRatePercent.divide(BigDecimal.valueOf(100), MC);
        return principal.multiply(rate, MC).multiply(years, MC).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateCompoundInterest() {
        BigDecimal rate = annualRatePercent.divide(BigDecimal.valueOf(100), MC);
        BigDecimal n = BigDecimal.valueOf(timesPerYear);
        BigDecimal onePlus = BigDecimal.ONE.add(rate.divide(n, MC), MC);
        BigDecimal periods = years.multiply(n, MC);
        BigDecimal factor = onePlus.pow(periods.intValue(), MC);
        return principal.multiply(factor, MC).subtract(principal, MC).setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateSimpleInterest(double principal, double rate, double years) {
        return calculateSimpleInterest(BigDecimal.valueOf(principal), BigDecimal.valueOf(rate), BigDecimal.valueOf(years));
    }

    public static BigDecimal calculateSimpleInterest(BigDecimal principal, BigDecimal rate, BigDecimal years) {
        BigDecimal r = rate.divide(BigDecimal.valueOf(100), MC);
        return principal.multiply(r, MC).multiply(years, MC).setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateCompoundInterest(double principal, double rate, int times, double years) {
        return calculateCompoundInterest(BigDecimal.valueOf(principal), BigDecimal.valueOf(rate), times, BigDecimal.valueOf(years));
    }

    public static BigDecimal calculateCompoundInterest(BigDecimal principal, BigDecimal rate, int times, BigDecimal years) {
        Interest i = new Interest(principal, rate, times, years);
        return i.calculateCompoundInterest();
    }

    public BigDecimal getPrincipal() { return principal; }
    public BigDecimal getAnnualRatePercent() { return annualRatePercent; }
    public int getTimesPerYear() { return timesPerYear; }
    public BigDecimal getYears() { return years; }

    @Override
    public String toString() {
        return "Interest{P=" + principal + ", rate%=" + annualRatePercent + ", n=" + timesPerYear + ", t=" + years + "}";
    }
}
