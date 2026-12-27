package Math;

public class bank {
    public static void main(String[] args) {
        int n = 20;
        System.out.println(leetBank(n));
    }
    public static int leetBank(int n){
        int remainingDays = n%7;
        int totalWeeks = n/7;
        int weeksTotal=0;
        for(int i=1; i<= totalWeeks; i++){
            weeksTotal += 21+(7*i);
        }
        int start = totalWeeks + 1;
        int remainingTotal =0;
        for(int i =0; i< remainingDays; i++){
            remainingTotal += start;
            start++;
        }
        return weeksTotal+remainingTotal;
    }
}
