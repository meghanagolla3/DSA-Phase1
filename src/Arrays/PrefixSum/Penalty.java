package Arrays.PrefixSum;

public class Penalty {
    public static void main(String[] args) {
        String customers = "NNNNN";
        System.out.println(bestMinPenalty(customers));

    }
    public static int bestMinPenalty(String s){
        int totalY =0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == 'Y'){
                totalY++;
            }
        }
        int totalN =0;
        int ans =totalY;
            int min1 = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == 'N'){
                totalN++;
            }else{
                totalY--;
            }
            int sum = totalN+totalY;
//            ans = Math.min(totalN+totalY, ans);
            if(sum < ans){
                ans = sum;
                min1 = i+1;

            }

        }

        return min1;
    }
}
