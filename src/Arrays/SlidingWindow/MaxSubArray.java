package Arrays.SlidingWindow;

public class MaxSubArray {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 1,1,7,8,9};
        int k = 3;
        System.out.println(maxSubarray(nums,k));
    }
    public static int maxSubarray(int[] nums, int k){
        int windowSize = 0;

        for(int i=0; i< k; i++){
            if(nums[i] != nums[k-i-1] || nums[i] != nums[k-1]){
                windowSize += nums[i];
            }

        }
        int maxSize = windowSize;
        for(int i = k; i < nums.length; i++){
            if(nums[i] == nums[i-k+1]) continue;
            windowSize += nums[i];
            windowSize -= nums[i-k];
            maxSize = Math.max(maxSize, windowSize);
        }
        return  maxSize;
    }
}
