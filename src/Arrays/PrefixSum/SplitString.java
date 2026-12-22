package Arrays.PrefixSum;

public class SplitString {
    public static void main(String[] args) {
        String s = "011101";
        System.out.println(splitString(s));
    }
    public static int splitString(String s){
        int totalSum = Integer.parseInt(s);
        int r ;
        int sum = 0;
        while(totalSum>0){
            r = totalSum%10;
            sum += r;
            totalSum = totalSum/10;
        }
        int ans =0;

        for(int i =0; i < s.length(); i++){
            int zeroes = 0;
            sum = sum - s.charAt(i);
            if(s.charAt(i) == 0){
                zeroes++;
            }

            ans = Math.max(sum + zeroes, ans);


        }
        return ans;
    }
}
