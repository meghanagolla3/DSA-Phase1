package Math;

public class EvenSumDiff {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 4, 6, 8};
        System.out.println(evenSum(nums));
    }
    public static int evenSum(int[] nums){
        int totalSum =0;
        for(int i=0; i< nums.length; i++){
            totalSum += nums[i];
        }
        int leftSum = nums[0];
        int count =0;
        for(int i=1; i< nums.length; i++){
            int rightSum = totalSum - leftSum;
            int diff = leftSum - rightSum;
            if(diff %2 ==0){
                count++;
            }
            leftSum+= nums[i];
        }
        return count;
    }
}
