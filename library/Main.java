package library;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);
            while(true){
            System.out.println("===============LIBRARY MANAGEMENT SYSTEM=============");     
            System.out.println("Select the operation that you want to perform:");
            System.out.println("\n1.Add Book\n2.Remove Book\n3.Search Book\n4.Update Book\n5.Display Books\n6.Issue Book\n7.Return Book\n8.Exit");
            int op = sc.nextInt();
            /*addBook()
            removeBook()
            searchBook()
            updateBook()
            displayBooks()
            issueBook()
            returnBook() */
            switch(op){
                case 1: {
                    System.out.print("Enter the id of the book: ");
                    int id = sc.nextInt();
                    System.out.println("Enter the title of the book: ");
                    String title = sc.next();
                    System.out.println("Enter the Author of the book :");
                    String author = sc.next();
                    System.out.println("Enter the category of the book: ");
                    String category = sc.next();
                    Book b = new Book(id, title, author, category, true);
                    lib.addbook(b);
                    break;
                }
                case 2:{
                    System.out.println("Enter the id that you want to remove the book");
                    int id = sc.nextInt();
                    lib.removeBook(id);
                    break;
                }
                case 3:{
                    System.out.println("Enter the Book Name that you want to search: ");
                    String name = sc.next();
                    System.out.println( lib.SearchBook(name));
                    break;
                }
                case 4:{
                    System.out.println("Enter the book id and details that you want to update : ");
                    int id = sc.nextInt();
                    System.out.println("Enter the author: ");
                    String author = sc.next();
                    System.out.println("Enter the category :");
                    String category = sc.next();
                    System.out.println("Enter the title:");
                    String title = sc.next();
                    lib.updateBook(id, author, category, title);
                    break;
                }
                case 5:{
                    System.out.println("The books in the Library are : ");
                    System.out.println(lib.displayBooks()); 
                    break;
                }
                case 6:{
                    System.out.println("Enter the book id that you want to issue:");
                    int id = sc.nextInt();
                    System.out.println(lib.issueBooks(id)); 
                    break;
                }
                case 7:{
                    System.out.println("Enter the bbok id that you want to return : ");
                    int id = sc.nextInt();
                    lib.returnBook(id);
                    break;
                }
                case 8:{
                    System.out.println("Thank you for using the application ");
                    sc.close();
                    return;
                }
                default:
                    System.out.println("Invalid option");
            }
            
    }        

    }

}
