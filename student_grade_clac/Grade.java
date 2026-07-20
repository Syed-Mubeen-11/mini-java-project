import java.util.*;

public class Grade{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Student Name:");
        String name = sc.nextLine();
        System.out.print("Enter the Student Roll No:");
        int roll= sc.nextInt();
        System.out.println("Enter the Marks in 5 subjects :");
        int maths = sc.nextInt();
        int science = sc.nextInt();
        int social = sc.nextInt();
        int geography = sc.nextInt();
        int english = sc.nextInt();

        int total = maths+science+social+geography+english;
        double avg = total/5;
        double per = (double)total/500*100;
       

        System.out.println("======================================");
        System.out.println("               "+name+" Student Report"+"                   ");
        System.out.println("========================================");

        System.out.println("Name:"+name);
        System.out.println("Roll No:"+roll);
        System.out.println("Maths:"+maths);
        System.out.println("Science:"+science);
        System.out.println("Social:"+social);
        System.out.println("Geograpghy:"+geography);
        System.out.println("English:"+english);

        System.out.println("Total:"+total);
        System.out.println("Average:"+avg);
        System.out.println("Percenatge:"+per+"%");

        if(per >=90 && per <=100)
            System.out.println("Grade : A+");
        else if(per >=80 && per <90)
            System.out.println("Grade :A");
        else if(per >=70 && per <79)
            System.out.println("Grade :B");
        else if(per >=60 && per <69)
            System.out.println("Grade :C");
        else if(per >=50 && per <59)
            System.out.println("Grade :D");
        else
            System.out.println("Fail");

        System.out.println("========================================");
        sc.close();
    }
}