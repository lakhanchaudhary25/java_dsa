package Recursion.Strings;

public class SkipACharacter {

    static void main() {
        String s= "hellehkejkekejejl";
        System.out.println(skip(s,0,'j'));

        System.out.println(skip2(s,'j'));
    }
    public static String skip2(String s,char a){

        if(s.isEmpty()){return "";}
        char ch  =s.charAt(0);
        if(ch== a){
            return skip2(s.substring(1),a);
        }
        else{
            return  ch+skip2(s.substring(1),a);
        }
    }


    public static String skip(String s, int index, char a) {
        StringBuilder sb = new StringBuilder();
        skipHelper(s, index, a, sb);
        return sb.toString();
    }
    public static void skipHelper(String s , int index, char a, StringBuilder sr){

        if(index>s.length()-1) return;

        if(s.charAt(index)!=a){

             sr.append(s.charAt(index));


        }
         skipHelper(s,index+1,a,sr);
    }
}
