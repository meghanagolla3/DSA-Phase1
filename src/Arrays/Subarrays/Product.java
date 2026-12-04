package Arrays.Subarrays;

public class Product {
    public static void main(String[] args) {
        int[] nums = new int[]{686, 28, 455, 675, 605, 29, 942, 48, 502, 889, 854, 206, 231, 796, 272, 565, 887, 969, 558, 13, 22, 455, 145, 804, 15};
        int k = 515854;
        System.out.println(product(nums,k));
    }
    public static int product(int[] nums, int k){
        int product =1;
        int n= nums.length;
        int count = 0;
        int start = 0;
        int end =0;
        while( end < n){
            product *= nums[end];

            if(product < k){
                count++;
            }else{
                start++;
                end=start;
                product=1;
                continue;
            }
            if(end == n-1){
                start++;
                end=start;
                product=1;
                continue;
            }

            end++;
        }
        return count;

    }
}
