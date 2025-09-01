import java.util.ArrayList;
import java.util.Scanner;

public class Students {

    Scanner in = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();
    Books b;

    public Students(Books books){
        b=books;
    }

    public void register_Student(){
        Student new_Student = new Student();
        while(isStudent(new_Student.getRegNo())!=null){
            System.out.println("Student with this register number already exits...");
            System.out.println("Enter the details again");
            new_Student = new Student();
        }
        
        while(studentWithExistingName(new_Student.getStudentName())){
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Student with this name already exits...");
            System.out.println("Enter the details again");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            new_Student = new Student();
        }
        students.add(new_Student);
    }

    public void showAllStudents(){
        if(students.size()==0){
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("No students registered...");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            return;
        }

        System.out.println("------------------------");
        System.out.println("Registeration No. Name");
        System.out.println("------------------------");
        for(Student s: students){
            System.out.println(s.getRegNo()+"\t\t"+s.getStudentName());
        }
    }

    public Student isStudent(String reg_No){
        for(Student s: students){
            if(s.getRegNo().equalsIgnoreCase(reg_No)){
                return s;
            }
        }
        return null;
    }

    public boolean studentWithExistingName(String name){
        for(Student s:students){
            if(s.getStudentName().equalsIgnoreCase(name)){
                return true;
            }
        }
        return false;
    }

    public void check_out_Book(){
        System.out.print("Enter Registeration Number : ");
        // in.nextLine();
        String regNo = in.nextLine();
        Student cur_Student = this.isStudent(regNo);
        if(cur_Student!=null){
            if(cur_Student.getCount()>=2){
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                System.out.println("The limit to borrow books has been reached..");
                System.out.println("Please return previously borrowed books, to borrow a new one.");
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                return;
            }
            b.showAllBooks();
            System.out.print("Enter the serial no. of the book to borrow : ");
            int n = in.nextInt();
            Book findBook = b.searchBySerialNo(n);
            while(findBook==null){
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                System.out.println("Book with serail no. "+n+" does not exist..");
                System.out.println("Please enter the correct serial number from the available books");
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                b.showAllBooks();
                n = in.nextInt();
                findBook = b.searchBySerialNo(n);
            }
            if(cur_Student.ifAlreadyBorrowed(findBook)){
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                System.out.println("This book has already been borrowed");
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                return;
            }
            if(findBook.getAvailableQuatity()<=0){
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                System.out.println("All the available books have been borrowed, please try later..");
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                return;
            }
            in.nextLine();
            cur_Student.checking_out(findBook);
        }
        else{
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Student with register no. "+regNo+" couldn't be found..");
            System.out.println("Enter the correct details or Get registered");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
        }
    }

    public void check_in_Book(){
        System.out.println();
        System.out.print("Enter Registeration Number : ");
        String regNo = in.nextLine();
        Student cur_Student = this.isStudent(regNo);
        if(cur_Student!=null){
            int flag = cur_Student.showBorrowedBooks();
            if(flag==0){
                return;
            }
            System.out.print("Enter the serial number of the book to be returned : ");
            int no = in.nextInt();
            Book findBook = b.searchBySerialNo(no);

            // while(findBook==null){
            //     System.out.println("Book with serail no. "+no+" does not exist..");
            //     System.out.println("Please enter the correct serial number from the list of books borrowed.");
            //     flag = cur_Student.showBorrowedBooks();
            //     System.out.print("Enter the serial number of the book to be returned : ");
            //     no = in.nextInt();
            //     findBook = b.searchBySerialNo(no);
            // }

            while(!cur_Student.ifAlreadyBorrowed(findBook)){
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                System.out.println("Book with serial no. "+no+" dosen't exist in your borrowed list.");
                System.out.println("Please re-enter the correct serial number of the book to be returned.");
                System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
                System.out.println("------------------------"); 
                System.out.println("\tList of Books Borrowed");
                System.out.println("------------------------");
                flag = cur_Student.showBorrowedBooks();
                System.out.print("Enter the serial number of the book to be returned : ");
                no = in.nextInt();
                findBook = b.searchBySerialNo(no);
            }
            in.nextLine();
            cur_Student.checking_in(findBook);
        }
        else{
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Student with register no. "+regNo+" couldn't be found..");
            System.out.println("Enter the correct details or Get registered");
            System.out.println("x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
        }
    }
}
