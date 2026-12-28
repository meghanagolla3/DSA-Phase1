package Arrays.PrefixSum;

import java.util.HashMap;

public class Divisible {
    public static void main(String[] args) {
        int[] nums = new int[]{-1,2,9};
        int k = 2;
        System.out.println(divisibleSum(nums, k));
    }
    public static int divisibleSum(int[] nums, int k){
        int sum =0;
        int count =0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i=0; i< nums.length; i++){
            sum += nums[i];
            int key = ((sum % k) + k) % k;

            if(map.containsKey(key)){
                int prev = map.get(key);
                count += prev;
            }
                map.put(key, map.getOrDefault(key,0)+1);

        }
        return count;
    }
}
