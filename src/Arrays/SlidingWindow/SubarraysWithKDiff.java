package Arrays.SlidingWindow;

import java.util.HashMap;

public class SubarraysWithKDiff {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 1, 3, 4};
        int k = 3;
        System.out.println(kDiff(nums,k));
    }

    public static int kDiff(int[] nums, int k){
        return atMost(nums,k) - atMost(nums, k-1);
    }
    public static int atMost(int[] nums, int k){
        int left =0;
        int count =0;
//        int right =0;
        HashMap<Integer, Integer> h = new HashMap<>();
        for(int right =0; right < nums.length; right++ ){
            h.put(nums[right], h.getOrDefault(nums[right],0)+1);
//            if(h.size() ==k) count++;
            while(h.size() >k){
                h.put(nums[left], h.get(nums[left])-1);
                if(h.get(nums[left])==0){
                    h.remove(nums[left]);
                }
                left++;


            }
            count+= right -left+1;

        }
        return count;
    }
}
