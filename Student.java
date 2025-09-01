import java.util.ArrayList;
import java.util.Scanner;

public class Student {

    Scanner in = new Scanner(System.in);
    private String registeration_Number;
    private String student_Name;

    private ArrayList<Book> books_Borrowed;
    private int count_of_Borrowed_Books;

    public Student(){

        System.out.print("Enter the Name of the Student : ");
        this.student_Name = in.nextLine();

        System.out.print("Enter the Registration Number of the Student : ");
        this.registeration_Number = in.nextLine();

        books_Borrowed = new ArrayList<>();
        count_of_Borrowed_Books = 0;

    }

    public void setRegNo(String registeration_Number){
        this.registeration_Number = registeration_Number;
    }

    public String getRegNo(){
        return registeration_Number;
    }

    public void setStudentName(String student_Name){
        this.student_Name = student_Name;
    }

    public String getStudentName(){
        return student_Name;
    }

    public void setCountOfBooks(int count){
        count_of_Borrowed_Books = count;
    }

    public int getCount(){
        return count_of_Borrowed_Books;
    }

    public int showBorrowedBooks(){
        if(count_of_Borrowed_Books==0){
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("This student hasn't borrowed any of the books");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            return 0;
        }
        System.out.println("Books borrowed by the "+student_Name+": "+count_of_Borrowed_Books);
        System.out.println("-----------------------------------------------");
        System.out.println("List of books borrowed by the "+student_Name);
        System.out.println("-----------------------------------------------");
        System.out.println("S.No \t Book Name \t Author Name");
        for(Book book: books_Borrowed){
            System.out.println(book.getSerialNo()+"\t"+book.getBookName()+"\t"+book.getAuthorName());
        }
        return 1;
    }

    public boolean ifAlreadyBorrowed(Book b){
        for(Book book: books_Borrowed){
            if(book==b){
                return true;
            }
        }
        return false;
    }

    public void checking_in(Book b){
        books_Borrowed.remove(b);
        count_of_Borrowed_Books--;
        b.setQuatity(b.getAvailableQuatity()+1);
    }

    public void checking_out(Book b) {
        books_Borrowed.add(b);
        count_of_Borrowed_Books++;
        b.setQuatity(b.getAvailableQuatity()-1);
    }
}
