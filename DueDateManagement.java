import java.time.LocalDate;

public class DueDateManagement {
    private LocalDate current;

    public void sendReminder(LocalDate currentDate) {
        for (Loan loan : Loan.loans) {
            if (!loan.isReturned()) {
                long daysUntilDue = loan.getReturnDate().toEpochDay() - currentDate.toEpochDay();
                if (daysUntilDue <= 3 && daysUntilDue >= 0) {
                    System.out.println("Reminder: The due date for the book " + Catalog.searchBookByBookId(loan.getBookId()).getTitle() + " is approaching on " + loan.getReturnDate() + ". Borrower: " + loan.getMemberId());
                }
            }
        }
    }

    public void handleOverdueBooks(LocalDate currentDate) {
        for (Loan loan : Loan.loans) {
            if (!loan.isReturned() && loan.getReturnDate().isBefore(currentDate)) {
                System.out.println("Overdue: The book " + Catalog.searchBookByBookId(loan.getBookId()).getTitle() + " is overdue. Borrower: " + loan.getMemberId());
            }
        }
    }

}
