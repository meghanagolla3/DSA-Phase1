package Arrays.PrefixSum;

import java.util.HashMap;

public class ContiguousArray {
    public static void main(String[] args) {
        int[] nums = new int[]{0,1,0,1};
        System.out.println(contiguousArray(nums));
    }
    public static int contiguousArray(int[] nums){
        int currentSum =0;
        int count =0;
        for(int i=0; i< nums.length; i++){
            if(nums[i] == 0){
                nums[i] = -1;
            }
        }
        HashMap<Integer, Integer> map =new HashMap<>();
        map.put(0,-1);
        int maxEle =0;
        for(int i=0; i< nums.length; i++){
            currentSum += nums[i];
            if(map.containsKey(currentSum)){
                int previousSum = map.get(currentSum);
                count = i- previousSum;
                maxEle = Math.max(count, maxEle);
            }else{
                map.put(currentSum, map.getOrDefault(currentSum,0)+i);
            }

        }
        return maxEle;
    }
}
