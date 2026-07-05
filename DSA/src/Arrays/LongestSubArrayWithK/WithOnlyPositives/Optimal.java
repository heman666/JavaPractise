package Arrays.LongestSubArrayWithK.WithOnlyPositives;

import java.util.HashMap;
import java.util.Map;

public class Optimal {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};

        int k = 6;

        longestSubArray(arr,k);
    }


    public static void longestSubArray(int[] nums, int k){
        int n = nums.length;
        int max_length = 0;
        if(nums.length == 0) return;
        int sum = 0;
        int l = 0, r = 0;
        while(r < n){
            sum += nums[r];

            while(l <= r && sum > k){
                sum -= nums[l];
                l++;
            }

            if(sum == k){
                max_length = Integer.max(max_length, r - l + 1);
            }
            r++;
        }

        System.out.println(max_length);
    }

//    public static void longestSubArray(int[] nums, int k){
//        int n = nums.length;
//        int max_length = 0;
//        if(nums.length == 0) return;
//        int sum = 0;
//        Map<Integer, Integer> map = new HashMap<>();
//        int i = 0;
//        while(i < n){
//            sum += nums[i];
//            if(sum == k){
//                max_length = Integer.max(max_length, i + 1);
//            }
//            else if(map.containsKey(sum - k)){
//                max_length = Integer.max(max_length, i - map.get(sum - k));
//            }
//
//            if(!map.containsKey(sum)){
//                map.put(sum, i);
//            }
//            i++;
//        }
//
//        System.out.println(max_length);
//
//
//    }



}
