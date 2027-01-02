class Solution {
    public int secondHighest(String s) {
        int max=Integer.MIN_VALUE;
        for(char ch:s.toCharArray()){
            if(ch-'0'>=0 && ch-'0'<=9){
                if(max<ch-'0')max=ch-'0';
            }
        }
        int smax=Integer.MIN_VALUE;
        for(char ch:s.toCharArray()){
            if(ch-'0'>=0 && ch-'0'<=9){
                if(smax<ch-'0' && ch-'0'<max){
                    smax=ch-'0';
                }
            }
        }
        if(smax==Integer.MIN_VALUE){
            return -1;

        }
        return smax;


    }
}