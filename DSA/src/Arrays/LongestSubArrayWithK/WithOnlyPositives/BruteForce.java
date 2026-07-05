package Arrays.LongestSubArrayWithK.WithOnlyPositives;

public class BruteForce {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};

        int k = 6;

        longestSubArray(arr,k);
    }

    public static void longestSubArray(int[] nums, int k){
        int n = nums.length;
        int max_length = 0;
        if(nums.length == 0 || k == 0) return;

        for(int i = 0; i< n; i++){
            int sum = 0;
            for(int j = i; j<n;j++){
                sum += nums[j];
                if(k == sum){
                    max_length = Integer.max(max_length, j - i + 1);
                }
            }
        }

        System.out.println(max_length);
    }
}
