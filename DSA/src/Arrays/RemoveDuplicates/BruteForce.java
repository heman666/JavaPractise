package Arrays.RemoveDuplicates;


// https://takeuforward.org/data-structure/remove-duplicates-in-place-from-sorted-array

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class BruteForce {
    public static void main(String[] args) {
        // Here we can either use a set or a hashmap
        int[] arr = new int[]{1,2,3,3,3,4,4,4,4,5};

        getUniqueElements(arr);
    }

    public static void getUniqueElements(int[] arr){
        Set<Integer> set = new HashSet<>();
        int index = 0;

        for(int num: arr){
            if(!set.contains(num)){
                set.add(num);
                arr[index++] = num;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

}
