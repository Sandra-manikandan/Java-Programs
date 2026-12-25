class Solution {
    public boolean isPalindrome(int x) {
        int num=x;
        int rem,d=0;
        while(num!=0 && num>0){
            rem=num%10;
            d=d*10+rem;
            num=num/10;
        }
        if(d==x)
            return true;
        else
            return false;
    }
}