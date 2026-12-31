package Arrays.PrefixSum;

import java.util.Arrays;

public class ProductOfArray {
    public static void main(String[] args) {
        int[] nums = new int[]{11, 2, 3, 4};
        System.out.println(Arrays.toString(productArray(nums)));
    }
    public static int[] productArray(int[] nums){
        int[] answer = new int[nums.length];
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        left[0]= 1;
        right[nums.length-1] = 1;
        for(int i=1; i < left.length; i++ ){
            left[i] = left[i-1] * nums[i-1];
        }
        for(int i=nums.length-1; i >0; i-- ){
            right[i-1] = right[i] * nums[i];
        }
        for(int i=0; i< nums.length; i++){
            answer[i] = left [i] * right[i];
        }
        return answer;
    }
}
