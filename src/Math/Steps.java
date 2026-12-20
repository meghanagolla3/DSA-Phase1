package Math;

public class Steps {
    public static void main(String[] args) {
        int num = 14;
        System.out.println(stepsCount(num));
    }
    public static int stepsCount(int num){
        int count =0;
        int i=num;
        while(i >0){
            if(num%2 == 0){
                num = num / 2;
                count++;
            }else{
                num = num -1;
                count++;
            }
            i = num;
        }

        return count;
    }
}
