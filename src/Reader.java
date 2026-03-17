public class Reader {
    private String firstName;
    private String lastName;
    private String cardNumber;
    private int borrowedCount;
    public Reader(String firstName, String lastName, String cardNumber, int borrowedCount) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.cardNumber = cardNumber;
        this.borrowedCount = borrowedCount;
    }
    public void printData() {
        System.out.println(firstName + " " + lastName + " " + cardNumber + " " + borrowedCount);
    }
    public void increaseBorrowedCount() {
        borrowedCount++;
        System.out.println("Borrowed count increased");
    }
    public void decreaseBorrowedCount() {
        if (borrowedCount > 0) {
            borrowedCount--;
            System.out.println("Borrowed count decreased");
        } else {
            System.out.println("Borrowed count cannot be negative");
        }
    }
}


