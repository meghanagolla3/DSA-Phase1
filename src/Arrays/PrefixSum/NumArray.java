package Arrays.PrefixSum;

public class NumArray {
    public static void main(String[] args) {

    }
        int[] prefix;
    public NumArray(int[] nums) {
         prefix = new int[nums.length];
         prefix[0] = nums[0];
        int sum =0;
        for(int i=0; i< nums.length; i++){
            sum += nums[i];
            prefix[i] = sum;
        }
    }

    public int sumRange(int left, int right) {
        if(left == 0){
            return prefix[right];
        }
        return prefix[right] - prefix[left-1];
    }
}
