package DSA_LeetCode.Easy;

class Solution {
    public int myAtoi(String s) {
        if(Character.isLetter(s.charAt(0))){
            return 0;
        }
        String strFinal="";
        int i=0;
        while (i < s.length()){
            if(s.charAt(i) == ' '){
                i++;
                continue;
            }
            else if(s.charAt(i) == '+' || s.charAt(i) == '-'){
                strFinal+=s.charAt(i);
                i++;
                break;
            }
            else{
                break;
            }
        }
        for(int j=i;j<s.length();j++){
            char str=s.charAt(j);
            if(Character.isDigit(str)){
                strFinal+=str;
            }
            else if(str == ' ' ){
                continue;
            }
            else{
                break;
            }
        }
        int n=0;
        n=Integer.parseInt(strFinal);
        return n;
    }
}
