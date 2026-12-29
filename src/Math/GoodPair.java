package Math;

import java.util.HashMap;

public class GoodPair {
    public static void main(String[] args) {
        int[] nums = new int[]{2,2,1};
        System.out.println(goodPair(nums));
    }
    public static int goodPair(int[] nums){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i< nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        int count =0;
        for(int i=0; i<map.size(); i++){
            int n = map.get(map.get(i));
            count += n*(n-1)/2;
        }
        return count;
    }
}
