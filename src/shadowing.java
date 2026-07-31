public class shadowing {
    // this concept is showing shadowing here x is using two times.
   static int x=90;
    public static void main(String[] args) {
        System.out.println(x); // printing the value 90
        int x=40;
        System.out.println(x); //printing the value 40
        fun(); //printing the value 90

    }
    static void fun(){
        System.out.println(x);
    }
}
