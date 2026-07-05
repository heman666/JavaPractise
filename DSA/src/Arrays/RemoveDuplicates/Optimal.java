package Arrays.RemoveDuplicates;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Optimal {
    public static void main(String[] args) {
        // Here we can either use a set or a hashmap
        int[] arr = new int[]{1,2,3,3,3,4,4,4,4,5};

        getUniqueElements(arr);
    }

    public static void getUniqueElements(int[] arr){
        if(arr.length <= 1){
            return;
        }

        int index = 0;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] != arr[index]){
                index++;
                arr[index] = arr[i];
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
