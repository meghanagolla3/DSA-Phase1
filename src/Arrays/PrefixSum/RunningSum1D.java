package Arrays.PrefixSum;

import java.util.Arrays;

public class RunningSum1D {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4};
        System.out.println(Arrays.toString(runningSum(nums)));
    }
    public static int[] runningSum(int[] nums){
        int sum =0;
        int[] ps = new int[nums.length];
        for(int i=0; i< nums.length; i++){
            sum+= nums[i];
            ps[i] = sum;
        }
        return ps;
    }
}
