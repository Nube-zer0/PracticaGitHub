package Array;

import java.util.Arrays;

public class ArrayCopy2 {
    public static void main(String[] args) {
        int [] array1 = {5,46,3,9};
        int [] array3 = new int[3];

        System.arraycopy(array1, 0, array3, 0, 1);
        System.arraycopy(array1, 2, array3, 1, 2);
        System.out.println(Arrays.toString(array3));
    }
}
