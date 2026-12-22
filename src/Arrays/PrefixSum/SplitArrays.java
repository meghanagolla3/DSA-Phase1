package Arrays.PrefixSum;

public class SplitArrays {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 3, 1, 0};
        System.out.println(splitArrays(nums));
    }
    public static int splitArrays(int[] nums){
        long totalSum =0;
        for(int i=0; i< nums.length; i++){
            totalSum+= nums[i];
        }
        int count=0;
        long firstSum =0;
//        int secondSum =0;
        for(int i=0; i< nums.length-1; i++){
            firstSum += nums[i];
            long secondSum = totalSum - firstSum;
            if(firstSum >= secondSum){
                count++;
            }
        }
        return count;
    }
}
