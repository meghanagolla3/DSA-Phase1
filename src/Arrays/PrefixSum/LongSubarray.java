package Arrays.PrefixSum;

import java.util.HashMap;

public class LongSubarray {
    public static void main(String[] args) {
        int[] nums = {94, -33, -13, 40, -82, 94, -33, -13, 40, -82};
        int k =52;
        System.out.println(longSubarray(nums,k));
    }
    public static int longSubarray(int[] nums, int k){
        int totalSum =0;
        int[] ps = new int[nums.length];
        ps[0] = nums[0];
        for(int i=1; i< nums.length; i++){
            ps[i] = ps[i-1] + nums[i];
        }
        int longLen =0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i =0;i< nums.length; i++){
            if(ps[i] == k){
                longLen = Math.max(longLen, i+1);
            }
            if(map.containsKey(ps[i]-k)){
                int len = i - map.get(ps[i] -k);
                longLen = Math.max(longLen, len);
            }
            if(!map.containsKey(ps[i])){
                map.put(ps[i],i);
            }
        }
        return longLen;
    }
}
