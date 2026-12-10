import java.util.ArrayList;
import java.util.List;
class Solution{
    static ArrayList<String>padRet(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit = up.charAt(0)-'0';
        int start =(digit-2)*3;
        int end = start +3;
        if(digit>7){
        start++;
        end++;
    }
    if (digit == 7 || digit == 9){
        end++;
    }
    ArrayList<String> list = new ArrayList<>();
    for(int i = start; i<end; i++){
        char ch = (char)('a' + i);
        list.addAll(padRet(p+ch,up.substring(1)));
    }
    return list;
}
public List<String>letterCombinations(String digits){
    if(digits.isEmpty()){
        return new ArrayList<>();
    }
    return padRet("",digits);
}
}