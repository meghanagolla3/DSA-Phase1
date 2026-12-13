package Arrays.PrefixSum;

import java.util.Arrays;

public class LeftAndRight {
    public static void main(String[] args) {
        int[] nums = new int[]{10, 4, 8, 3};
        System.out.println(Arrays.toString(leftAndRight(nums)));
    }
    public static int[] leftAndRight(int[] nums){
        int totalSum =0;
        int leftSum =0;
        for(int i=0; i< nums.length; i++){
            totalSum += nums[i];
        }
        int rightSum=0;
        int sum =0;
        int[] answer = new int[nums.length];
        for(int i=0; i< nums.length; i++){
            sum += nums[i];
            rightSum = totalSum - leftSum - sum;
            leftSum += nums[i];
            answer[i] = Math.abs(rightSum);
        }
        return answer;
    }
}
