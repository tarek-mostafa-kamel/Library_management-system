package library.calculator;

public class DefaultLateFeeCalculator implements LateFeeCalculator {

    @Override
    public double calculateLateFee(int overdueDays) {

        if (overdueDays <= 0) {
            return 0;
        }

        return overdueDays * 5;
    }
}