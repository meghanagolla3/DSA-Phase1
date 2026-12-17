package Arrays.PrefixSum;

public class MinValue {
    public static void main(String[] args) {
        int[] nums = new int[]{-3, 2, -3, 4, 2};
        System.out.println(minValue(nums));
    }
    public static int minValue(int[] nums){
        int min =Integer.MAX_VALUE;
        int sum =0;
        for(int i=0; i< nums.length; i++){
            sum += nums[i];
            min = Math.min(min, sum);
        }
        int startValue =0;
        startValue = Math.max(1, 1-min);
        return startValue;
    }
}
