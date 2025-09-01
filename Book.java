import java.util.Scanner;

public class Book {

    Scanner in = new Scanner(System.in);

    private int serail_No;
    private String book_Name;
    private String author_Name;
    private int book_Quantity;

    public Book() {

        System.out.println();
        System.out.print("Enter serial number of book : ");
        this.serail_No = in.nextInt();

        in.nextLine();

        System.out.print("Enter name of the book : ");
        this.book_Name = in.nextLine();

        System.out.print("Enter the author name : ");
        this.author_Name = in.nextLine();

        System.out.print("Enter the number of books available : ");
        this.book_Quantity = in.nextInt();

    }

    public void setSerialNo(int serail_No) {
        this.serail_No = serail_No;
    }

    public int getSerialNo() {
        return serail_No;
    }

    public void setBookName(String book_Name) {
        this.book_Name = book_Name;
    }

    public String getBookName() {
        return book_Name;
    }

    public void setAuthorName(String author_Name) {
        this.author_Name = author_Name;
    }

    public String getAuthorName() {
        return author_Name;
    }

    public void setQuatity(int book_Quantity) {
        this.book_Quantity = book_Quantity;
    }

    public int getAvailableQuatity() {
        return book_Quantity;
    }

}
