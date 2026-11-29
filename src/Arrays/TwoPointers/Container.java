package Arrays.TwoPointers;

import java.util.Map;

public class Container {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 1};
        System.out.println(Area(nums));
    }
    public static int Area(int[] nums){
        int maxArea = 0;
        int left = 0;
        int right = nums.length-1;
        while(left < right){
            int h = Math.min(nums[left], nums[right]);
            int width = right - left;
            int area = width * h;
            maxArea = Math.max(area, maxArea);
            if(nums[left] < nums[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxArea;
    }
}
