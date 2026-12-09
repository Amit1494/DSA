class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map=new boolean[128][128];
        for(char m[]:mappings){
            map[m[0]][m[1]]=true;
        }
        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++){
            int j=0;
            for( j=0;j<sub.length();j++){
                if(s.charAt(i+j)==sub.charAt(j)){
                    continue;
                }
                else if(s.charAt(i+j)!=sub.charAt(j)){
                    if(map[sub.charAt(j)][s.charAt(i+j)]==true){
                        continue;
                    }
                    else {
                        break;
                    }
                }
                
                
            }
             if(j==sub.length()){
                    return true;
                }
        }
        return false;
    }
}