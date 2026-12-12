class Solution {
    public boolean judgeSquareSum(int c) {
        if(c==0||c==1) return true;
        for(int i=0;i<Math.sqrt(c);i++)
        {
            int a=(int)Math.sqrt(c-(i*i));
            int b=i;
            if((a*a+b*b)==c) return true;            
        }
        return false;
    }
}