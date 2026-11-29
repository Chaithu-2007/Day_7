
public abstract class LibraryMember {

    private int memberId;
    private String memberName;

    public LibraryMember(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public abstract int calculateBorrowLimit();

    public void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Borrow Limit: " + calculateBorrowLimit());
    }
}