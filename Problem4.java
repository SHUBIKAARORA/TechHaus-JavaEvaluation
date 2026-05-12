import java.util.Scanner;
public class Problem4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String x=sc.nextLine();
        boolean result=check(x);
        if(result){
            System.out.println("Equal number of upper and lower case characters");
        }
        else{
            System.out.println("The number of upper and lower case characters are not equal");
        }
    }
    static boolean check(String x){
        char[] list=x.toCharArray();
        int l=0;
        int u=0;
        for(int i=0;i<list.length;i++){
            if(list[i]>='A' && list[i]<='Z'){
                u++;
            }
            else if(list[i]>='a' && list[i]<='z'){
                l++;
            }
        }
        if(l==u){
            return true;
        }
        else{
            return false;
        }
    }
}