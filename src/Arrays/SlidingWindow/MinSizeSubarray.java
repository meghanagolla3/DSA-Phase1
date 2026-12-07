package Arrays.SlidingWindow;

public class MinSizeSubarray {
    public static void main(String[] args) {
        int target = 11;
        int[] nums = new int[]{1, 1};
        System.out.println(minSize(nums, target));
    }
    public static int minSize(int[] nums, int k){
        int left =0;
        int right =0;
        int length =0;
        int minLen =Integer.MAX_VALUE;
        int sum =0;
        while(right <= nums.length-1){
            sum += nums[right];
            while(sum > k){
                sum -= nums[left];
                left++;
            }
            if(sum== k){
                minLen =Math.min(right-left+1, minLen);

            }
            right++;
        }
        if(minLen== Integer.MAX_VALUE) return 0;
        return minLen;
    }
}
