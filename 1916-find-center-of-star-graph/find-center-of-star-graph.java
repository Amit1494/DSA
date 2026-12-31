class Solution {
    public int findCenter(int[][] edges) {
        // int n=edges.length;
        // HashMap<Integer,Integer> hash=new HashMap<>();
        // for(int i=0;i<edges.length;i++){
        //     hash.put(edges[i][0],hash.getOrDefault(edges[i][0],0)+1);
        //     hash.put(edges[i][1],hash.getOrDefault(edges[i][1],0)+1);
        // }
        // for(int i=0;i<edges.length;i++){
        //     if(hash.get(edges[i][1])==n-1){
        //         return edges[i][1];
        //     }
        // }
        // return -1;
        if(edges[0][0]==edges[1][0]){
            return edges[1][0];
        }
        else if(edges[0][0]==edges[1][1]){
            return edges[1][1];
        }
        else if(edges[0][1]==edges[1][1]){
            return edges[1][1];
        }
        else if(edges[0][1]==edges[1][0]){
            return edges[1][0];
        }
        return -1;
    }

}