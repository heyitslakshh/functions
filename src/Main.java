import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static <string> void main(String[] args) {
//        swap(34,78);
        int rom[]={2,3,90,89};
        change(rom);
        System.out.println(Arrays.toString(rom));

    }
    static void change(int arr[]){
        arr[0]=99;
    }
//    static void swap(int a , int b ){
//        int temp=b;
//        b=a;
//        a=temp;
//        System.out.println(a+"  "+b);
//
//    }

//          sum();
//          int ans = sum2();
//        System.out.println(ans);
//        int woo= sum3(20,39);
//        System.out.println(woo);
//        greet();
//
//
//    }
//    static void greet(){
//        System.out.println("hello");
//    }
//
//
//
//    static void sum(){
//            Scanner sc = new Scanner(System.in);
//            System.out.println("enter the first number:");
//            int a = sc.nextInt();
//            System.out.println("enter the second number:");
//            int b= sc.nextInt();
//           int sum = a + b;
//            System.out.println("the sum of two numbers" +" "+ sum);
//    }
//    static int sum2(){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter the first number:");
//        int a = sc.nextInt();
//        System.out.println("enter the second number:");
//        int b= sc.nextInt();
//        int sum = a + b;
//        return sum;
//    }
//    static int sum3(int a, int b){
//        int sum = a+b ;
//
//        return sum;




}