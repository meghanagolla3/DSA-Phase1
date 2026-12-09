package Arrays.SlidingWindow;

public class NiceSubarray {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2};
        int k = 2;
        System.out.println(niceSubarray(nums, k));
    }

    public static int niceSubarray(int[] nums, int k){
        return atMost(nums, k) - atMost(nums, k-1);
    }

    public static int atMost(int[] nums, int k){
        int left =0;
        int odd =0;
        int count =0;
        for(int right=0; right < nums.length; right++){
            if(nums[right] % 2 != 0){
                odd++;
            }
            while(odd > k){
                if(nums[left] %2 != 0){
                    odd--;
                }
                left++;

            }
            count += right -left +1;
        }
        return count;
    }
}
