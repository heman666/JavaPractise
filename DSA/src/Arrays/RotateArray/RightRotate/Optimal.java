package Arrays.RotateArray.RightRotate;

import java.util.Arrays;

public class Optimal {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};

        int k = 6;

        rightRotate(arr,k);
    }

    public static void rightRotate(int[] nums, int k) {
        if(nums.length <= 1) return;

        k = k % nums.length;
        int n = nums.length;

        reverse(nums, 0, n - k - 1);
        reverse(nums, n - k, n-1);
        reverse(nums, 0 , n-1);

        System.out.println(Arrays.toString(nums));

    }

    public static void reverse(int[]arr, int l, int r){
        while(l < r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
}
