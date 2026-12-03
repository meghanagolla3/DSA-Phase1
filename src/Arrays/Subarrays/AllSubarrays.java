package Arrays.Subarrays;

public class AllSubarrays {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        allSub(nums);
    }
    public static void allSub(int[] nums){
        for(int i =0; i< nums.length; i++){
            for(int j=i; j<nums.length; j++){
                System.out.println();
                for (int k=i; k<=j; k++){
                    System.out.print(nums[k] + " ");
                }
            }
        }
    }
}
