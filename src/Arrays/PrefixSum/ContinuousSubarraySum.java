package Arrays.PrefixSum;

import java.util.HashMap;

public class ContinuousSubarraySum {
    public static void main(String[] args) {
        int[] nums = {0,1,2};
        int k=0;
        System.out.println(SubSum(nums, k));
    }
    public static boolean SubSum(int[] nums, int k){
        int sum =0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i=0; i< nums.length; i++){
            sum += nums[i];
            int r=0;
            int key;
            if(k ==0){
                key= sum;
            }else{
                 key = sum % k;
            }
            if(map.containsKey(key)){
                int prev = map.get(key);
                int diff = i- prev;
                if(diff >= 2) return true;
            }else{
                map.put(key, i);
            }
        }
        return false;
    }
}
