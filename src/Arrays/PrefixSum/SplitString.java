package Arrays.PrefixSum;

public class SplitString {
    public static void main(String[] args) {
        String s = "011101";
        System.out.println(splitString(s));
    }
    public static int splitString(String s){
        int zeroes =0;
        int ones =0;
        int ans=0;
        for(int i=0; i< s.length(); i++){
            if(s.charAt(i) == '1'){
                ones++;
            }
        }
        for(int i=0; i< s.length()-1; i++){
            if(s.charAt(i) =='0'){
                zeroes++;
            }else{
                ones--;
            }
            ans = Math.max(zeroes +ones,ans);

        }
        return ans;
    }
}
