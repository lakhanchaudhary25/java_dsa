package Recursion.Strings;

public class SkipAString {

    static void main() {
        System.out.println(skip("helloapplehello","apple"));
    }

    public static String skip(String s,String sr) {
        if (s.isEmpty()) return "";


        if(s.startsWith(sr)){
            return skip(s.substring(sr.length()),sr);
        }
        else{
                return s.charAt(0)+ skip(s.substring(1),sr);
    }

    }
}
