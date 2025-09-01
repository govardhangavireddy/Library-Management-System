import java.util.ArrayList;
import java.util.Scanner;

public class Books {

    Scanner in = new Scanner(System.in);
    ArrayList<Book> books = new ArrayList<>();


    public void addBook() {
        Book new_book = new Book();
        while(snoAlreadyExists(new_book.getSerialNo())){
            System.out.println();
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Book with this serial no. "+new_book.getSerialNo()+" already exist...");
            System.out.println("Please re-enter the details with new serial no.");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");

            new_book = new Book();
        }
        while(titleAlreadyExist(new_book.getBookName())){
            System.out.println();
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Book with this title "+new_book.getBookName() +" already exist...");
            System.out.println("Please re-enter the details with new title");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            new_book = new Book();
        }
        books.add(new_book);
    }

    public boolean titleAlreadyExist(String name) {
        for(Book b: books){
            if(b.getBookName().equalsIgnoreCase(name)){
                return true;
            }
        }
        return false;
    }

    public boolean snoAlreadyExists(int s_n) {
        for(Book b:books){
            if(b.getSerialNo()==s_n){
                return true;
            }
        }
        return false;
    }

    public void updateBookQuantityBySNo(int new_Quantity, int serail_No) {
        Book b = this.searchBySerialNo(serail_No);
        while(b==null){
            System.out.println();
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Book with serial no. "+serail_No+" doesn't exist..");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println();
            System.out.print("Please re-enter the correct serial no. : ");
            serail_No = in.nextInt();
            b = this.searchBySerialNo(serail_No);
        }
        b.setQuatity(b.getAvailableQuatity()+new_Quantity);
    }

    public void updateBookQuantityByName(int new_Quantity, String book_Name) {
        Book b = this.searchByBookName(book_Name);
        while(b==null){
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Book with title "+book_Name+" doesn't exist..");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.print("Please re-enter the correct Title : ");
            in.nextLine();
            book_Name = in.nextLine();
            b = this.searchByBookName(book_Name);
        }
        b.setQuatity(b.getAvailableQuatity()+new_Quantity);
    }

    public Book searchBySerialNo(int serail_No) {
        for (Book b : books) {
            if (b.getSerialNo() == serail_No) {
                return b;
            }
        }
        return null;
    }

    public Book searchByBookName(String book_Name) {
        for (Book b : books) {
            if (b.getBookName().equalsIgnoreCase(book_Name)) {
                return b;
            }
        }
        return null;
    }

    public void searchByAuthorName(String author_Name) {
        ArrayList<Book> author_books = new ArrayList<>();

        for (Book b : books) {
            if (b.getAuthorName().equalsIgnoreCase(author_Name)) {
                author_books.add(b);
            }
        }
        if(author_books.size()==0){
            System.out.println();
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("No books available by "+author_Name);
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            return;
        }

        System.out.println("----------------------------------------------------------------");
        System.out.println("| S.No \t| Book Name \t| Author Name \t| Available Quantity |");
        System.out.println("----------------------------------------------------------------");

        for(Book b: author_books){
            printSearchBook(b);
        }

    }

    public void showAllBooks() {
        if (books.size()==0) {
            System.out.println("No books available...");
            return;
        }
        System.out.println("----------------------------------------------------------------");
        System.out.println(" |S.No \t| Book Name \t| Author Name \t| Available Quantity |");
        System.out.println("----------------------------------------------------------------");
        for (Book b : books) {
            System.out.println("----------------------------------------------------------------");
            System.out.println("| "+b.getSerialNo() + "\t| " + b.getBookName() + "\t| " + b.getAuthorName() + "\t| "
                    + b.getAvailableQuatity()+" |");
            System.out.println("----------------------------------------------------------------");
        }
    }

    public void printSearchBook(Book b){

            System.out.println("----------------------------------------------------------------");
            System.out.println("| "+b.getSerialNo() + "\t| " + b.getBookName() + "\t| " + b.getAuthorName() + "\t| "
                    + b.getAvailableQuatity()+" |");
            System.out.println("----------------------------------------------------------------");
    }
}