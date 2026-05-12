import java.util.Scanner;
public class Problem8{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter in the format (00h 00m 00s)");
        String input=sc.nextLine();
        System.out.println("The total number of seconds:"+seconds(input));
    }
    static int seconds(String s){
        int result=0;
        String[] subparts=s.split(" ");
        for(String ch:subparts){
            int t=Integer.parseInt(ch.substring(0,ch.length()-1));
            String u=ch.substring(ch.length()-1);
            if(u.equals("h")){
                result=result+(t*3600);
            }
            else if(u.equals("m")){
                result=result+(t*60);
            }
            else if(u.equals("s")){
                result=result+t;
            }
        }
        return result;
    }
}