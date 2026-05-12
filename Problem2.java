import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
public class Problem2{
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the Array");
        int x=sc.nextInt();
        Integer[] arr=new Integer[x];
        System.out.println("Enter the array elements");
        for(int i=0;i<x;i++){
           arr[i]=sc.nextInt();
        }
        sortArray(arr);
        System.out.println("The Sorted Array is:");
        printArray(arr);
        sc.close();
    }
    static void sortArray(Integer[] arr){
        Arrays.sort(arr,Collections.reverseOrder());
    }
    static void printArray(Integer[] arr){
        for(int num:arr){
            System.out.print(num + " ");
        }
    }
}