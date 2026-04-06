import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Loan {
    private String loanId;
    private String memberId;
    private String bookId;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private static boolean isReturned;
    protected static ArrayList<Loan> loans = new ArrayList<>();

    protected Loan(String loanId, String memberId, String bookId, LocalDate issueDate, LocalDate returnDate) {
        this.loanId = loanId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        isReturned = false;
        loans.add(this);
    }

    public static int loanBorrowBook(String loanId, Member member, String bookId) {
        Book book = Catalog.searchBookByBookId(bookId);
        if (book != null && book.getAvailabilityStatus() == AvailabilityStatus.available) {
            LocalDate issueDate = LocalDate.now();
            LocalDate returnDate = LocalDate.now().plusDays(14);
            new Loan(loanId, member.getMemberId(), bookId, issueDate, returnDate);
            book.setAvailabilityStatus(AvailabilityStatus.notAvailable);
            member.setBooksBorrowed(book);
            System.out.println("Book " + book.getTitle() + " borrowed successfully:  " + issueDate + "  You should return before:  " + returnDate);
            return 1;
        } else {
            if (book != null) {
                System.out.println(" the book " + book.getTitle() + " is already borrowed your request is pending");
                PendingRequestsQueue.addPendingRequest(book);
                return 0;
            } else {
                return 0;
            }
        }
    }

    public static boolean loanReturnBook(String loanId, Member member, String bookId) {
        Loan loan = Loan.searchLoan(loanId);
        if (loan != null) {
            Book book = Catalog.searchBookByBookId(bookId);
            if (book.getAvailabilityStatus() == AvailabilityStatus.notAvailable) {
                LocalDate returnDate = LocalDate.now();
                book.setAvailabilityStatus(AvailabilityStatus.available);
                System.out.println("Book " + book.getTitle() + " returned successfully  " + returnDate);
                isReturned = true;
                member.removeBooksBorrowed(book);
                return true;
            } else {
                System.out.println("The book " + book.getTitle() + " was not borrowed");
                return false;
            }
        } else {
            System.out.println("LOAN NOT FOUND !!");
            return false;
        }
    }

    public static void displayLoan() {
        if (loans.isEmpty()) {
            System.out.println("THERE ARE NO LOANS !!");
        } else {
            for (Loan loan : loans) {
                System.out.println(loan.toString());
            }
        }
    }

    public static Loan searchLoan(String loanId) {
        for (Loan loan : loans) {
            if (loanId.equalsIgnoreCase(loan.getLoanId())) {
                System.out.println("Loan was found");
                return loan;
            }
        }
        System.out.println("Loan not found");
        return null;
    }

    public boolean isOverdue() {
        return LocalDate.now().isAfter(returnDate) && !isReturned;
    }

    public static void generateOverdueBooksReport() {
        System.out.println("Overdue Books:");
        if (loans.isEmpty()) {
            System.out.println("No loans available");
        } else {
            for (Loan loan : loans) {
                if (loan.isOverdue()) {
                    Book book = Catalog.searchBookByBookId(loan.bookId);

                    if (book == null) {
                        System.out.println("Book not found for loan ID: " + loan.getLoanId());
                        continue;
                    }
                    Member member = null;

                    for (Member m : Member.getLibraryMembers()) {
                        if (m.getMemberId().equals(loan.getMemberId())) {
                            member = m;
                            break;
                        }
                    }
                    if (member == null) {
                        System.out.println("Member not found for loan ID: " + loan.getLoanId());
                        continue;
                    }
                    displayLoan();
                }
            }
        }
    }


    public static void generatePopularGenresReport() {
        Map<Genre, Integer> genreCount = new HashMap<>();
        for (Loan loan : loans) {
            Book book = Catalog.searchBookByBookId(loan.bookId);
            if (book != null) {
                Genre genre = book.getGenre();
                genreCount.put(genre, genreCount.getOrDefault(genre, 0) + 1);
            }
        }

        System.out.println("Popular Genres:");
        if (genreCount.isEmpty()) {
            System.out.println("No genres available.");
        } else {
            for (Map.Entry<Genre, Integer> entry : genreCount.entrySet()) {
                System.out.println(" Genre: " + entry.getKey() + " , Count: " + entry.getValue());
            }
        }
    }

    public String getLoanId() {
        return loanId;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void setReturned(boolean returned) {
        isReturned = returned;
    }

    public String toString() {
        return "Loan Id: " + loanId +
                " , Member Id: " + memberId +
                " , Book Id: " + bookId +
                " , Issue Date: " + issueDate +
                " , Returned Date: " + returnDate +
                " , Is Returned: " + isReturned;
    }
}