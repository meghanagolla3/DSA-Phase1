package Arrays.PrefixSum;

import java.util.Arrays;

public class ProductOfArray {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4};
        System.out.println(Arrays.toString(productArray(nums)));
    }
    public static int[] productArray(int[] nums){
        int[] answer = new int[nums.length];
        // answer[0] = nums
        answer[0] = 1;
        int next = 0;
        int pro = 1;
        for(int i=0; i< nums.length; i++){
            pro *= nums[i];
        }
        for(int i=1; i<= nums.length-1; i++){
            answer[next] = pro * answer[i-1];
            next++;
        }
        return answer;
    }
}
