package Array;

import java.util.Arrays;

public class ArrayCopy {
    public static void main(String[] args) {

        int [] array1 = {5,46,3,9};
        int [] array2 = {12};
        int [] array3 = new int[5];

        System.arraycopy(array1, 0, array3,0 ,2 );
        System.arraycopy(array2, 0, array3,2 ,1 );
        System.arraycopy(array1, 2, array3,3 ,2 );
        System.out.println(Arrays.toString(array3));
    }
}
