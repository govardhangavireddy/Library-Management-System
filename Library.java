import java.util.Scanner;

public class Library {

    public void showOptionsList() {
        System.out.println("---------------------------");
        System.out.println(
                "Enter 1 to Add Book \nEnter 2 to Update Book \nEnter 3 to Register Student \nEnter 4 to Show All Students \nEnter 5 to Show All Books \nEnter 6 to Search Book \nEnter 7 to Check-Out Book \nEnter 8 to Check-In Book");
        System.out.println("---------------------------");
    }

    public void showUpdateOptions() {
        System.out.println("---------------------------");
        System.out.println("\t\t To find and update, please enter.. \t\t");
        System.out.println("---------------------------");
        System.out.println("| 1 | Search By Serial No. |\n| 2 | Search By Book Name |");
        System.out.println("-------------------------------------------");
        System.out.print("Enter your choice : ");

    }

    public void showSearchOptions() {
        System.out.println("-------------------------------------------");
        System.out.println("\t\t To search a book, please enter.. \t\t");
        System.out.println("-------------------------------------------");
        System.out.println("| 1 | Search by Serial No. |\n| 2 | Search by Book Title |\n| 3 | Serach by Author Name |");
        System.out.println("-------------------------------------------");
        System.out.print("Enter your choice : ");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Library l = new Library();
        Books b = new Books();
        Students s = new Students(b);

        int choice;
        int searchChoice;
        int updateChoice;
        int new_Stock;
        Book temp;

        do {
            System.out.println("---------------------------");
            System.out.println("\tList of Options");
            l.showOptionsList();
            System.out.println();
            System.out.print("Enter your choice : ");
            choice = in.nextInt();
            in.nextLine();
            switch (choice) {
                case 1:
                    b.addBook();
                    break;
                case 2:
                    l.showUpdateOptions();
                    updateChoice = in.nextInt();
                    switch (updateChoice) {
                        case 1:
                            System.out.println();
                            System.out.print("Enter the serial number of the book to be updated : ");
                            int serail_no = in.nextInt();
                            System.out.print("Enter the Quantity of the new stock arrived : ");
                            new_Stock = in.nextInt();
                            while (new_Stock <= 0) {
                                System.out.println("New stock arrived must be greater than 0");
                                System.out.println("Please re-enter the correct stock");
                            }
                            b.updateBookQuantityBySNo(new_Stock, serail_no);
                            break;

                        case 2:
                            System.out.println();
                            System.out.print("Enter the title of the book to be updated : ");
                            in.nextLine();
                            String title = in.nextLine();
                            System.out.print("Enter the Quantity of the new stock arrived : ");
                            new_Stock = in.nextInt();
                            while (new_Stock <= 0) {
                                System.out.println("New stock arrived must be greater than 0");
                                System.out.println("Please re-enter the correct stock");
                            }
                            b.updateBookQuantityByName(new_Stock, title);
                            break;

                        default:
                            System.out.println("Enter either 1. or 2.");
                            break;
                    }
                    break;

                case 3:
                    s.register_Student();
                    break;

                case 4:
                    s.showAllStudents();
                    break;

                case 5:
                    b.showAllBooks();
                    break;

                case 6:
                    l.showSearchOptions();
                    searchChoice = in.nextInt();
                    switch (searchChoice) {
                        // ArrayList<Book> temp = new ArrayList<>();
                        case 1:
                            int s_n = in.nextInt();
                            temp = b.searchBySerialNo(s_n);
                            if(temp==null){
                                System.out.println();
                                System.out.println("Book with serial no. "+s_n+" dosen't exist");
                                break;
                            }
                            System.out.println("| S.No | Book Name | \t Author Name \t | Available Quantity |");
                            b.printSearchBook(temp);
                            break;

                        case 2:
                            in.nextLine();
                            String title = in.nextLine();
                            temp = b.searchByBookName(title);
                            if(temp==null){
                                System.out.println();
                                System.out.println("Book with title "+title+" dosen't exist");
                                break;
                            }
                            System.out.println("| S.No | Book Name | \t Author Name \t | Available Quantity |");
                            b.printSearchBook(temp);
                            break;

                        case 3:
                        in.nextLine();
                            String author_name = in.nextLine();
                            b.searchByAuthorName(author_name);
                            break;

                        default:
                        System.out.println();
                            System.out.println("Enter between 1-3");
                            break;
                    }
                case 7:
                    s.check_out_Book();
                    break;

                case 8:
                    s.check_in_Book();
                    break;
                default:
                System.out.println();
                    System.out.println("Enter between 0-8");
                    break;
            }
        } while (choice != 0);

        in.close();
    }
}
