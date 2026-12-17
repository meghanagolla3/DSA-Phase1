package Arrays.PrefixSum;

public class SumOdd {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 4, 2, 5, 3};
        System.out.println(sumOdd(arr));
    }
    public static int sumOdd(int[] nums){
        int j=0;
        int totalSum =0;
        int sum =0;
        int arrSum =0;
        if(nums.length%2 !=0){
            for(int i=0; i< nums.length; i++){
                arrSum += nums[i];
            }
        }
        int i=0;
        while(j < nums.length ){
            if((j-i+1) % 2 !=0 || j-i < nums.length/2 ){
                sum += nums[j];
                j++;
            }else {
                totalSum += sum;
                sum -= nums[i];
                i++;
            }
        }
        return totalSum+arrSum+sum;
    }
}
