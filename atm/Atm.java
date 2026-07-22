import java.util.*;
public class Atm {
    static int Balance =10000;
    public static void main(String[] args) {
        System.out.println("Welcome to the ATM");
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Check Balance\n2.Deposit\n3.Withdraw\n4.Exit");
            int op =sc.nextInt();
           switch (op) {
            case 1:int bal = check();
                System.out.println("The Balance of your account is "+bal);
                break;
            case 2:int amt=  deposit(sc);
                if(amt!=-1)
                    System.out.println(amt);
                else
                    System.out.println("Don't enter the negative amount");
                break;
            case 3: int money = withdraw(sc);
                if(money==-1)
                    System.out.println("You doesn't have sufficeint money");
                else
                    System.out.println("The widthdrawl amount is" +money);
                break; 
            default: if(op!=4) {
                System.out.println("Invalid Option");
            }
                   
        }
        if(op==4){
                System.out.println("Thank you visit again");
                break;
            }  
    }
       

    }
    public static  int check(){
        return Atm.Balance;
    }

    public static int deposit(Scanner sc){
        System.out.println("Please the amount that you want to deposit:");
        int amount = sc.nextInt();
        
        if(amount>0){
            Atm.Balance+=amount;
            return Atm.Balance;
        }
        else{
            return -1;
        }
    }

    public static int withdraw(Scanner sc){
        System.out.print("please enter the amount that you want to withdraw");
        int withd = sc.nextInt();
     
        if(Atm.Balance - withd >10000){
            Atm.Balance= Atm.Balance-withd;
            return withd;
        }
        else{
            return -1;
        }
    }

    

    
}