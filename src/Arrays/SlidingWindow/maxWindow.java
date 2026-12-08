package Arrays.SlidingWindow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class maxWindow {
    public static void main(String[] args) {
        int[] nums = new int[]{1,-1};
        int k = 1;
        System.out.println(Arrays.toString(maxWin(nums, k)));
    }
    public static int[] maxWin(int[] nums, int k){
        ArrayList<Integer> arr = new ArrayList<>();
        int left =0;
        int maxEle =Integer.MIN_VALUE;
        for(int right =0; right<nums.length; right++){
//            maxEle = Math.max(nums[right], maxEle);
            if(right >= k){
                left++;
            }
            maxEle =Integer.MIN_VALUE;
            for(int i = left; i <= right; i++){
                maxEle = Math.max(nums[i], maxEle);
            }
            if(right -left+1 == k){
                arr.add(maxEle);
            }

        }
        int[] array = arr.stream()
                .mapToInt(Integer::intValue)
                .toArray();
        return array;
    }
}
