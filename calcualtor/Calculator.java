import java.util.*;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("========== SCIENTIFIC CALCULATOR ==========");
            System.out.println("please select which operation do you wan to perform : ");
            System.out.println("1. Addition\n2. Subraction \n3.Multiplication \n4.Division \n5. Square \n6. Cube \n7. Factorial \n8. Exit");
            int op = sc.nextInt();
            switch (op) {
                case 1:
                    System.out.println("How many numbers do you want ot perform addition : 2 or 3 ");
                    int n = sc.nextInt();
                    if(n==2){
                        int a = sc.nextInt();
                        int b =sc.nextInt();
                        System.out.println(add(a,b));
                    
                    }
                    else{
                        int a = sc.nextInt();
                        int b =sc.nextInt();
                        int c = sc.nextInt();
                        System.out.println(add(a,b,c));
                    } 
                    break;
                case 2: {int a = sc.nextInt();
                        int b =sc.nextInt();
                        System.out.println(subtract(a,b));  
                }
                    break;
                case 3: {
                        int a = sc.nextInt();
                        int b =sc.nextInt();
                        System.out.println(multiply(a,b));  
                }
                    break;
                case 4: {
                        int a = sc.nextInt();
                        int b =sc.nextInt();
                        System.out.println(divide(a,b));  
                };  
                    break;
                case 5: {
                        int b =sc.nextInt();
                        System.out.println(square(b));  
                }  
                    break;
                case 6:{
                        int b =sc.nextInt();
                        System.out.println(cube(b));  
                }
                    break;
                case 7:{
                        int b =sc.nextInt();
                        System.out.println(factorial(b));  
                }  
                    break;
                case 8:
                    {
                        System.out.println("Thank you ");
                        sc.close();
                        return;
                    }
                default:
                    System.out.println("Enter the valid option ");
                    break;
            }
        }
        
    }

    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {   // Overloaded method
        return a + b + c;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    static double divide(int a, int b) {
        return (double) a / b;
    }

    static int square(int a) {
        return a * a;
    }

    static int cube(int a) {
        return a * a * a;
    }

    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    
}
