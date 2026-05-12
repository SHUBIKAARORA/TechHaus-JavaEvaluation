import java.util.Scanner;
public class Problem9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a two-digit integer: ");
        int number = sc.nextInt();
        if (isSpecial(number)) {
            System.out.println(number + " is a special two-digit integer.");
        } 
        else {
            System.out.println(number + " is not a special two-digit integer.");
        }

    }
    static boolean isSpecial(int number){
        if (number < 10 || number > 99) {
            return false;
        }
        int firstDigit = number / 10;
        int secondDigit = number % 10;
        int result = firstDigit + secondDigit+ (firstDigit * secondDigit);
        return result == number;
    }
}