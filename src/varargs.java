import java.util.Arrays;
//note variable arguments always used in last

public class varargs {
    public static void main(String[] args) {
        arr(89,4,2,23);

    }
    static void arr(int ...v){
        System.out.println(Arrays.toString(v));
    }
}
