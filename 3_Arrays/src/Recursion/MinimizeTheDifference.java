package Recursion;

public class MinimizeTheDifference {
    static void main() {
        int[][] mat = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(minimize(mat,12));
    }



    static int minimize(int[][] mat, int target){
        int row=0;
        int sum=0;
        return helper(mat,target,row,sum);

    }

    static int helper(int[][]mat, int target, int row , int sum ){

        if(row>=mat.length){
            return Math.abs(target-sum);
        }
        int min= Integer.MAX_VALUE;
        for( int num :mat[row]){

            int ans = helper(mat,target,row+1,sum+num);

            min = Math.min(ans,min);


        }

        return min;
    }




}
