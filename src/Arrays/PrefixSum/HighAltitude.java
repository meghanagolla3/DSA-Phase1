package Arrays.PrefixSum;

public class HighAltitude {
    public static void main(String[] args) {
        int[] gain = new int[]{-52};
        System.out.println(highAltitude(gain));
    }
    public static int highAltitude(int[] nums){
        int[] ps = new int[nums.length];
        ps[0] =nums[0];
        if(nums.length ==1){
            if(nums[0] >= 0){
                return nums[0];
            }
        }
        int maxEle = 0;
        for(int i= 1; i< nums.length; i++){
            maxEle = Math.max(ps[i-1], maxEle);
            ps[i] = ps[i-1] + nums[i];
            maxEle = Math.max(ps[i], maxEle);
        }
        return maxEle;
    }
}
