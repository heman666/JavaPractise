package Arrays.RotateArray.LeftRotate;

import java.util.Arrays;

public class BruteForce {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};

        int k = 6;

        leftRotate(arr,k);
    }

    public static void leftRotate(int[] nums, int k) {
        if(nums.length <= 1) return;

        k = k % nums.length;
        int n = nums.length;

        for(int i = 0; i < k; i++){
            int num = nums[0];
            for(int j = 1; j < n; j++){
                 nums[j-1] = nums[j];
            }
            nums[n-1] = num;
        }

        System.out.println(Arrays.toString(nums));
    }
}
