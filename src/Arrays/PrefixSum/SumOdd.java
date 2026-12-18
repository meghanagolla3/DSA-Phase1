package Arrays.PrefixSum;

public class SumOdd {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 4, 2, 5, 3};
        System.out.println(sumOdd(arr));
    }
    public static int sumOdd(int[] nums){
        int result =0;
        int n = nums.length;
        int j=0;
        int i=0;
        while(i<= n-1){
            if(j-i+1 % 2 !=0){
                result += nums[i] * (i+1) * (n - i);
                i++;
            }
            if(j-i+1 >= i){
                j++;
            }
        }
        return result;
    }
}
