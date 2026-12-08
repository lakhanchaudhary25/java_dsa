package Recursion.Level1;

public class CountZeros {


      public static int counting( int n , int count){
          if(n==0){
              return count;
          }
          else if(n%10==0){
              count++;
              return counting(n/10,count);
          }
          else return counting(n/10,count);
      }

    static void main() {
        System.out.println(counting(1020220300,0));
    }
}
