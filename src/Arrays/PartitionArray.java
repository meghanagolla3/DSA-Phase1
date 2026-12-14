package Arrays;

public class PartitionArray {
    public static void main(String[] args) {
        int[] arr = new int[]{0,0,0,0};
        System.out.println(partitionArray(arr));
    }
    public static boolean partitionArray(int[] nums){
        int temp =0;
        int count=0;
        int total =0;
        for(int i=0; i< nums.length; i++){

            total += nums[i];
        }
        int part = total/3;
        if(total%3 !=0) return false;
        for(int i=0; i<nums.length; i++){
            temp+= nums[i];
            if(part == temp) {
                count++;
                temp=0;
            }
            if(count > 3 && temp == 0) return true;
        }

        return count == 3;
    }
}
