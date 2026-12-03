package Arrays.Subarrays;

public class EqualSum {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        System.out.println(equalSum(nums));
    }
    public static boolean equalSum(int [] nums){
        int total = 0;
        int leftSum =0;
        for (int num : nums) {
            total += num;
        }
        for(int i = 0; i< nums.length; i++){
            leftSum += nums[i];

            int rightSum = total - leftSum;

            if(leftSum == rightSum) return true;
        }
        return false;
    }
}
