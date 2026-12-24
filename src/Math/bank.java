package Math;

public class bank {
    public static void main(String[] args) {
        int n = 20;
        System.out.println(leetBank(n));
    }
    public static int leetBank(int n){
        int count =0;
        int some =1;
        int track =1;
        for(int i =1; i<=n; i++){
            count += some;
            if(track ==7){
                some = some-5;
                track=0;
            }

            some++;
            track++;

        }
        return count;
    }
}
