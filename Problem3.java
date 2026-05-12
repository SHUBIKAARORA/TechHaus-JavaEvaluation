import java.util.Scanner;
public class Problem3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number");
        int x=sc.nextInt();
        System.out.println("Enter the second number");
        int y=sc.nextInt();
        System.out.println("The bigger number is :"+bigger(x,y));
    }
    static int bigger(int x,int y){
        return x>y?x:y;
    }
}