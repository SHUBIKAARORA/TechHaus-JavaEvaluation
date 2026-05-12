import java.util.Scanner;
public class Problem6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Principal Amount");
        double p=sc.nextDouble();
        System.out.println("Enter the Rate of interest");
        double r=sc.nextDouble();
        System.out.println("Enter the number of months");
        int n=sc.nextInt();
        System.out.printf("The total interest earned when compounded monthly is : %.2f ",calculate(p,r,n));

    }
    static double calculate(double principal,double rate,int months){
        rate=rate/100;
        double amount=principal*Math.pow((1+rate/12),months);
        return amount-principal;
    }
}