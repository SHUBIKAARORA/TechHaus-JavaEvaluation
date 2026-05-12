import java.util.Scanner;
public class Problem5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your salary");
        double x=sc.nextDouble();
        System.out.println("The tax on this income is:"+tax(x));
    }
    static double tax(double x){
        double tax=0.0;
        if(x<=250000){
            return tax;
        }
        else if(x<=500000){
            tax=0.10*(x-250000);
            return tax;
        }
        else if(x<=1000000){
            tax=0.10*(250000)+0.20*(x-500000);
            return tax;
        }
        else {
            tax=0.10*(250000)+0.20*(500000)+0.30*(x-1000000);
            return tax;
        }
    }
}