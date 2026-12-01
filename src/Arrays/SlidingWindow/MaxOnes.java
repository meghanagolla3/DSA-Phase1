package Arrays.SlidingWindow;

import java.util.HashMap;

public class MaxOnes {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 0, 1, 1,0,1};
        System.out.println(maxOnes(nums));
    }
    public static int maxOnes(int[] nums){
        int max = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i< nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
            if(nums[i]==0){
                map.clear();
                continue;
            }
            int count = map.get(1);
            max = Math.max(max, count);

        }
        return max;
    }
}
