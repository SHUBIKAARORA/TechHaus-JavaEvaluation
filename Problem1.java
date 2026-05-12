import java.util.Scanner;
public class Problem1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int number=sc.nextInt();
        int result=countDigits(number);
        System.out.println("The number of digits are:"+result);
    }

    static int countDigits(int no){
        if(no==0){
            return 1;
        }
        int no1=Math.abs(no);
        int count=0;
        while(no1!=0){
            no1=no1/10;
            count++;
        }
        return count;
    }
}