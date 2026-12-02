package Arrays.SlidingWindow;

public class MaxOnesIII {
    public static void main(String[] args) {
        int[] nums = new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        int k = 3;
        System.out.println(maxOnes(nums,k));
    }
    public static int maxOnes(int[] nums, int k){
        int left = 0;
        int zeroCount = 0;
        for(int i = 0; i< nums.length; i++){
            if(nums[i] == 0) zeroCount++;
            if(zeroCount > k){
                if(nums[left] == 0) zeroCount--;
                left++;
            }
        }
        return nums.length - left;
    }
}
