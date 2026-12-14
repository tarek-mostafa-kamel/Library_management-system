
public class BorrowRecord {

    private int recordId;
    private BOOK book;
    private Member member;

    private int dueDay;
    private int returnDay;

    private OverdueCalculator overdueCalculator;
    private LateFeeCalculator lateFeeCalculator;

    public BorrowRecord(int recordId, BOOK book, Member member,
                        int dueDay,
                        OverdueCalculator overdueCalculator,
                        LateFeeCalculator lateFeeCalculator) {

        this.recordId = recordId;
        this.book = book;
        this.member = member;
        this.dueDay = dueDay;
        this.overdueCalculator = overdueCalculator;
        this.lateFeeCalculator = lateFeeCalculator;
    }

    public void returnBook(int returnDay) {
        this.returnDay = returnDay;
        book.setAvailable(true);
    }

    public int getOverdueDays() {
        return overdueCalculator.calculateOverdueDays(dueDay, returnDay);
    }

    public double getLateFee() {
        int overdueDays = getOverdueDays();

        return lateFeeCalculator.calculateLateFee(overdueDays);
    }
}
