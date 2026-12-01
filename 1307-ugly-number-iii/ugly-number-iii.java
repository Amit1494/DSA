class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1;
        long r = 2_000_000_000L;
        long result=0;
        while(l<=r){
            long mid=l+(r-l)/2;
            if(countUgly(mid,a,b,c)>=n){
                result=mid;
                r=mid-1;
            }
            else{l=mid+1;}
        }
        return (int)result;
    }
    public long countUgly(long range,int a,int b,int c){
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ac=lcm(a,c);
        long abc=lcm(ab,c);
        return range/a+range/b+range/c-range/ab-range/bc-range/ac+range/abc;
    }
     long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

     long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

     long lcmThree(long a, long b, long c) {
        return lcm(lcm(a, b), c);
    }
}
