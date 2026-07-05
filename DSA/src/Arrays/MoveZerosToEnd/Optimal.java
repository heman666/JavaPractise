package Arrays.MoveZerosToEnd;

import java.util.Arrays;

public class Optimal {

    public static void main(String[] args) {
        int[] arr = new int[]{1 ,0 ,2 ,3 ,0 ,4 ,0 ,1};

        pushZerosToLast(arr);
    }

    public static void pushZerosToLast(int[] nums){
        int firstZero = -1;
        for(int i = 0; i < nums.length; i++){
            if( nums[i] == 0){
                firstZero = i;
                break;
            }
        }

        for(int j = firstZero + 1; j < nums.length; j++){
            if(nums[j] != 0){
                int temp = nums[j];
                nums[j] = nums[firstZero];
                nums[firstZero] = temp;
                firstZero++;
            }
        }

        System.out.println(Arrays.toString(nums));
    }


}
