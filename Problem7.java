import java.util.Scanner;
public class Problem7{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the average retail inflammation(in %)");
        double x=sc.nextDouble();
        System.out.println("Enter the years");
        int y=sc.nextInt();
        System.out.println("The compounded retail inflation is:"+(int)calculate(x,y)+"%");
    }
    static double calculate(double x,int y){
        double calc=Math.pow((1+(x/100)),y);
        double result=(calc-1)*100;
        return Math.ceil(result);
    }
}