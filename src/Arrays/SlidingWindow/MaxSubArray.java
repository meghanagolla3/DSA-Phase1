package Arrays.SlidingWindow;

import java.util.HashMap;
import java.util.HashSet;

public class MaxSubArray {
    public static void main(String[] args) {
        int[] nums = new int[]{1,2,2};
        int k = 2;
        System.out.println(maxSubarray(nums,k));
    }
    public static int maxSubarray(int[] nums, int k){
        HashMap<Integer,Integer> h = new HashMap<>();
        int maxSum =0;
        int windowSum =0;
        for(int i=0; i< nums.length; i++){
            windowSum += nums[i];
            h.put(nums[i], h.getOrDefault(nums[i],0)+1);

            if(i>=k){
                windowSum -= nums[i-k];
                int count = h. get(nums[i-k]);

                if(count ==1){
                    h.remove(nums[i-k]);
                }else{
                    h.put(nums[i-k], count-1);
                }
            }
            if(i>=k-1 && h.size()==k){
                maxSum = Math.max(maxSum, windowSum);
            }
        }
        return maxSum;
    }
}
