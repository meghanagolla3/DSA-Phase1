package Arrays.PrefixSum;

public class MaxAbsSum {
    public static void main(String[] args) {
        int[] nums = new int[]{-7, -1, 0, -2, 1, 3, 8, -2, -6, -1, -10, -6, -6, 8, -4, -9, -4, 1, 4, -9};
        System.out.println(maxAbsSum(nums));
    }

    public static int maxAbsSum(int[] nums) {
        int res1 = nums[0];
        int res2 = nums[0];
        int maxEnd = nums[0];
        int minEnd = nums[0];
        int res = 0;
        for (int i = 1; i < nums.length; i++) {
            maxEnd = Math.max(maxEnd + nums[i], nums[i]);
            res1 = Math.max(res1, maxEnd);
        }
        for (int i = 1; i < nums.length; i++) {
            minEnd = Math.min(minEnd + nums[i], nums[i]);
            res2 = Math.min(res2, minEnd);
        }
        res = Math.max(Math.abs(res1), Math.abs(res2));
        return res;
    }
}
