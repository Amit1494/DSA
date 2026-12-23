class Solution {
    public long appealSum(String s) {
        long res=0;
        long curr=0;
        HashMap<Character,Integer> last=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int prev=last.getOrDefault(ch,-1);
            int contribution=i-prev;
            curr=curr+contribution;
            res=curr+res;
            last.put(ch,i);
        }
        return res;
    }
}