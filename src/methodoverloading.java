public class methodoverloading {
    public static void main(String[] args) {
        // method overloading is a type of polymorphism in java .
//        here we can use the same object name but the parameters of the object should be diffrent .
so(89);
so("shail");
    }
    static void so(int a ){
        System.out.println(a);
    }
    static void so(String na ){
        System.out.println(na);
    }
}
