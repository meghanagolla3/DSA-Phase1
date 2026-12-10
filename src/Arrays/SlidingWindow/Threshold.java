package Arrays.SlidingWindow;

public class Threshold {
    public static void main(String[] args) {
        int[] arr = new int[]{2, 2, 2, 2, 5, 5, 5, 8};
        int k = 3;
        int threshold = 4;
        System.out.println(threshold(arr, k, threshold));
    }
    public static int threshold(int[] nums, int k, int threshold){
//        double avg =0;
        int windowSum = 0;
        int count = 0;
        for(int i =0; i< k; i++){
            windowSum += nums[i];
        }
        int target = k * threshold;
        if(windowSum >= target) {
            count++;
        }
        for(int i =k; i< nums.length; i++){
//            windowSum += nums[i];
            windowSum += nums[i] - nums[i-k];
//            avg = (double) windowSum/k;
            if(windowSum >= target){
                count++;
//                avg =0;
            }
        }
        return count;
    }
}
