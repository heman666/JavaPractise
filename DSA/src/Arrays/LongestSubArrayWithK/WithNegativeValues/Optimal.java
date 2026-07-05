package Arrays.LongestSubArrayWithK.WithNegativeValues;

import java.net.Inet4Address;
import java.util.HashMap;
import java.util.Map;

public class Optimal {
    public static void main(String[] args) {
        int[] arr = new int[]{10, 5,2,7,1,-10};

        int k = 0;

        longestSubArray(arr,k);
    }

    public static void longestSubArray(int[] nums, int k){
        int n = nums.length;
        int max_length = 0;
        if(nums.length == 0) return;
        int sum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        int i = 0;
        while(i < n){
            sum += nums[i];
            if(sum == k){
                max_length = Integer.max(max_length, i + 1);
            }
            else if(map.containsKey(sum-k)){
                max_length = Integer.max(max_length, i - map.get(sum - k));
            }

            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
            i++;
        }

        System.out.println(max_length);


    }

}
