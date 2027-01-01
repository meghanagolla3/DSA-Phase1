package Math;

public class ClosestPerson {
    public static void main(String[] args) {
        int x = 2;
        int y = 7;
        int z = 4;
        System.out.println(closestPerson(x,y,z));
    }
    public static int closestPerson(int x, int y, int z){
        int dis1 = Math.abs(z-x);
        int dis2 = Math.abs(z-y);
        if(dis1 < dis2){
            return 1;
        }else if(dis2 < dis1){
            return 2;
        }else{
            return 0;
        }
    }
}
