import java.util.*;
public class Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            int attempt =0;
            Random r = new Random();
            int num = r.nextInt(1,100);
            System.out.println("Guess a number from 1 - 100");
            while(true){
                System.out.println("Guess the number : ");
                int n = sc.nextInt();
                attempt++;
                if(n>num){
                    System.out.println("You are guessing too high");
                    
                }
                else if(n<num){
                    System.out.println("you are guessing too low");
                
            }


                else{
                    System.out.println("yes you are correct");
                    System.out.println("The number of attempts you have taken is "+attempt);
                    break;
                }
            }
            System.out.println("Do you want to continue(y/n):");
            char c = sc.next().charAt(0);
            if(c=='n'){
                System.out.println("Thanks for playing");
                break;
            }
        }
        sc.close();
    }
    
}
