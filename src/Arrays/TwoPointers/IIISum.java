package Arrays.TwoPointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class IIISum {
    public static void main(String[] args) {
        int[] nums = new int[]{-1, 0, 1, 2, -1, -4};
        System.out.println(sum(nums));

    }
    public static List<List<Integer>> sum(int[] nums){
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for(int i =0; i< nums.length-2; i++){
            int j= i+1;
            int k = nums.length-1;
            if(i >0 && nums[i] == nums[i-1]){
                continue;
            }
            while(j < k){
                int total = nums[i] + nums[j] + nums[k];
                if(total ==0){
                    list.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                    while(j<k && nums[j] ==nums[j-1]){
                        j++;
                    }
                    while(j<k && nums[k] == nums[k+1]){
                        k--;
                    }
                }else if(total < 0){
                    j++;
                }else{
                    k--;
                }
            }
        }
        return list;
    }
}
