package LeetcodeProblems;

public class PallindromeNumber {

    static boolean isPallindrome(int k){

        int originalNum=k;
        int reversedNum=0;

        if(k<0 || (k%10==0 && k!=0)){
            return false;
        }

        while( k>0){
            int lastDigit=k%10;
            reversedNum=(reversedNum*10)+lastDigit;
           k= k/10;
        }

        if(originalNum==reversedNum){
            return true;
        }
        return false;
    }

    public static void main(String[] args){
        int n =121;
        int n1=1222;

        System.out.println(isPallindrome(n));
        System.out.println(isPallindrome(n1));
    }
}
