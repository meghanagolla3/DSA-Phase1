package Arrays.SlidingWindow;

import java.util.HashMap;

public class FruitsIntoBusket {
    public static void main(String[] args) {
        int[] nums = {3,3,3,1,2,1,1,2,3,3,4};
        System.out.println(maxLen(nums));

    }
    public static int maxLen(int[] nums){
        int k = 2;
        HashMap<Integer,Integer> h = new HashMap<>();
        int left =0;
        int maxFruits = 0;
        int count =0;
        for(int right =0; right < nums.length; right++){
            h.put(nums[right],h.getOrDefault(nums[right],0)+1);
            while(h.size() >k){
                h.put(nums[left], h.get(nums[left])-1);
                if(h.get(nums[left])== 0){
                    h.remove(nums[left]);
                }
                left++;
            }
            maxFruits = Math.max(maxFruits, right-left+1);
        }
        return maxFruits;
    }
}
