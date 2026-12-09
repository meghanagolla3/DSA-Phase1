package Arrays.SlidingWindow;

import java.util.HashMap;

public class BinarySum {
    public static void main(String[] args) {
        int[] nums = new int[]{0,0,0,0,0};
        int goal = 0;
        System.out.println(binarySum(nums, goal));
    }
    public static int binarySum(int[] nums, int goal){
        return atMost(nums, goal) - atMost(nums, goal-1);
    }
    public static int atMost(int[] nums, int goal){
        int left = 0;
        int count =0;
        int sum = 0;
        if(goal <0) return 0;
//        HashMap<Integer, Integer> h = new HashMap<>();
        for(int right = 0; right< nums.length; right++){
//            h.put(nums[right], h.getOrDefault(nums[right],0)+1);
            sum+= nums[right];
            while(sum> goal){
                sum -= nums[left];
                left++;
            }
            count += right-left+1;
        }
        return count;
    }
}
