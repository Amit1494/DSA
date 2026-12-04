class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        while(i<s.length()/2+1){
            int j=s.length()-1-i;
           
             if(s.charAt(i)==s.charAt(j)){
                return i;
            }
             if(i==j)return i;

            i++;
        }
        return -1;
    }
}