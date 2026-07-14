import java.util.Scanner;
public class Basiccalculator {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Number");
        
        int a = sc.nextInt();
        System.out.println("Enter Operator");
        String b = sc.next();
        System.out.println("Enter the SECOND Number");
        int c = sc.nextInt();

        switch(b){
            case "+" : int d = a + c;
            System.out.println(d);
            break;
            case "-" : int e = a - c;
            System.out.println(e);
            break;
            case "/" : int f = a/c;
            System.out.println(f);
            break;
            case "*" : int g = a*c;
            System.out.println(g);
            break;

        }
    }   
}
