package library.calculator;

public class DefaultOverdueCalculator implements OverdueCalculator {

    @Override
    public int calculateOverdueDays(int dueDay, int returnDay) {

        if (returnDay > dueDay) {
            return returnDay - dueDay;
        } else {
            return 0;
        }
    }
}