class Book{
    private int bookId;
    private String bookName;
    private boolean available=true;

    Book(int bookId,String bookName){
        this.bookId=bookId;
        this.bookName=bookName;
    }
    public boolean isAvailable(){
        return available;
    }
    public void issueBook(){
        available=false;
    }
    public void returnBook(){
        available=true;
    }
    public void displayBook(){
        System.out.println("Book ID: "+bookId);
        System.out.println("Book Name: "+bookName);
        System.out.println("Available: "+available);
    }
}
class Member{
    private int memberId;
    private String memberName;

    Member(int memberId,String memberName){
        this.memberId=memberId;
        this.memberName=memberName;
    }
    void displayMember(){
        System.out.println("Member ID: "+memberId);
        System.out.println("Member Name: "+memberName);
    }
}
class Library{
    void borrowBook(Book b,Member m){
        if(b.isAvailable()){
            b.issueBook();
            System.out.println("Book borrowed successfully");
        }
        else{
            System.out.println("Book is already issued");
        }
    }
    void returnBook(Book b){
        if(!b.isAvailable()){
            b.returnBook();
            System.out.println("Book returned successfully");
        }
        else{
            System.out.println("Book was not issued");
        }
    }
}
public class Main23{
    public static void main(String[] args){
        Book b=new Book(101,"Java Programming");
        Member m=new Member(1,"Bhavana");
        Library l=new Library();

        m.displayMember();
        b.displayBook();

        l.borrowBook(b,m);
        b.displayBook();

        l.borrowBook(b,m);

        l.returnBook(b);
        b.displayBook();
    }
}