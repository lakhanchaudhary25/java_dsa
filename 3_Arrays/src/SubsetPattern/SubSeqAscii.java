package SubsetPattern;

import java.awt.image.AreaAveragingScaleFilter;
import java.util.ArrayList;

public class SubSeqAscii {


    static void printSubsets(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);

        printSubsets(p+ch,up.substring(1));
        printSubsets(p,up.substring(1));
        printSubsets(p+(ch+0),up.substring(1));

    }

    static void main() {
        printSubsets(" ", "abc");
    }
    }

