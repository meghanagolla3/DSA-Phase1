package Arrays.Subarrays;

public class Product {
    public static void main(String[] args) {
        int[] nums = new int[]{10, 5, 2, 6};
        int k = 100;
        System.out.println(product(nums,k));
    }
    public static int product(int[] nums, int k){
        int product =1;
        int total =1;
        int n= nums.length;
        int chance = n*(n+1) /2;
        for(int i=0; i< nums.length; i++){
            total *=nums[i];
        }
        for(int i= nums.length-1; i>=0; i--){
            product *= nums[i];

            int div = total / product;

            if(div != k) chance--;
        }
        return chance+1;
    }
}
