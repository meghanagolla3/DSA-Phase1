package Arrays.TwoPointers;

import java.util.Arrays;

public class TwoSumII {
    public static void main(String[] args) {
        int[] nums = {2,7,11,13};
        System.out.println(Arrays.toString(towSum(nums,9)));
    }
    public static int[] towSum(int[] nums, int target){
        int left =0;
        int right = nums.length-1;
        while(left < right){
            int sum = nums[left] + nums[right];
            if(sum == target){
                return new int[]{left+1, right+1};
            }else if(sum > target){
                right --;
            }else{
                left++;
            }

        }
        return new int[]{};
    }
}
