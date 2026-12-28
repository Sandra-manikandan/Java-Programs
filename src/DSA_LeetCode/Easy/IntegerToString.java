class Solution {
    public int myAtoi(String s) {

        int i = 0;
        int len = s.length();


        while (i < len && s.charAt(i) == ' ') {
            i++;
        }


        boolean isNegative = false;

        if (i < len && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if (s.charAt(i) == '-') {
                isNegative = true;
            }
            i++;
        }

        // Build number
        long n = 0;

        while (i < len && Character.isDigit(s.charAt(i))) {

            int digit = s.charAt(i) - '0';

            n = n * 10 + digit;

            // Check overflow
            if (!isNegative && n > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            if (isNegative && -n < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        if (isNegative) {
            n = -n;
        }

        return (int)n;
    }
}

// class Solution {
//     public int myAtoi(String s) {
//         if(Character.isLetter(s.charAt(0))){
//     return 0;
// }
//             String strFinal="";
//             int i=0;
//         while (i < s.length()){
//             if(s.charAt(i) == ' '){
//                 i++;
//                 continue;
//             }
//             else if(s.charAt(i) == '+' || s.charAt(i) == '-'){
//                 strFinal+=s.charAt(i);
//                 i++;
//                 break;
//             }
//             else{
//                 break;
//             }
//         }
//         for(int j=i;j<s.length();j++){
//            char str=s.charAt(j);
//             if(Character.isDigit(str)){
//                 strFinal+=str;
//             }
//             else if(str == ' ' ){
//                 continue;
//             }
//             else{
//                 break;
//             }
//         }
//         // int n=0;
//         //  n = Integer.valueOf(strFinal);

//         int n = 0;
// boolean isNegative = false;
// int startIndex = 0;

// // Check for a negative or positive sign at the start
// if (strFinal.charAt(0) == '-') {
//     isNegative = true;
//     startIndex = 1;
// } else if (strFinal.charAt(0) == '+') {
//     startIndex = 1;
// }

// // Loop through each character and build the integer
// for (int ii = startIndex; ii < strFinal.length(); ii++) {
//     char c = strFinal.charAt(ii);
//     int digit = c - '0'; // Converts char '0'-'9' to int 0-9
//     n = n * 10 + digit;
// }

// if (isNegative) {
//     n = -n;
// }
//         return n;
//     }
// }