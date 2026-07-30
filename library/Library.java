package library;

import java.util.*;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Student> students = new ArrayList<>();


    public void addbook(Book b){
        books.add(b);
        System.out.println("Book added Scusessfully");
    }

    public void removeBook(int id){
        for(int i=0;i<books.size();i++){
            if(books.get(i).getId()==id){
                books.remove(i);
                System.out.println("Book removed sucessfully");
            }
        }
       
    }

    public String SearchBook(String Name){
        for(Book bk:books){
            if(bk.getTitle().equals(Name))
                return "Book is found";
        }
        return "Book is not found";
    }
    
    public void updateBook(int id,String auth, String cat, String title){
        for(Book bk:books){
            if(bk.getId()==id){
                bk.setAuthor(auth);
                bk.setCategory(cat);
                bk.setTitle(title);
                System.out.println("Updated Sucessfully");
            }
        }
    }

    public boolean issueBooks(int id){
        for(Book bk:books){
            if (bk.getId()==id) {
                if(bk.isAvailable()) {
                    System.out.println("Your book has been issued");
                    bk.setAvailable(false);
                    return true;
                }
            }
        }
        System.out.println("Book already issued");              
        return false;
    }

    public ArrayList<Book> displayBooks(){
        return books;
    }

    public void returnBook(int id){
        for(Book bk:books){
            if (bk.getId()==id) {
                bk.setAvailable(true);
        }
    }
}

    public int availableBooks(){
        int c = 0;
        for(Book bk : books){
            if(bk.isAvailable()){
                c++;
                System.out.println(bk.getTitle());
            }
        }
        return c;
    
    }


}
