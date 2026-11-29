class Solution {
    int find(int x,int []parent){
        if(parent[x]==x)return x;
        return parent[x]=find(parent[x],parent);
    }
    void union(int a,int b,int[] parent){
        int pa=find(a,parent);
        int pb=find(b,parent);
        if(pa!=pb)parent[pa]=pb;

    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int []parent=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        boolean[] result=new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
        int u=requests[i][0];
        int v=requests[i][1];
        int pu=find(u,parent);
        int pv=find(v,parent);
        if(pu==pv){result[i]=true;
        continue;
        }
        boolean valid=true;
        for(int []r:restrictions){
            int px=find(r[0],parent);
            int py=find(r[1],parent);
            if((px==pu && py==pv)||(px==pv &&py==pu)){
                valid=false;
                break;

            }
        }
        if(valid){
            union(pu,pv,parent);
            result[i]=true;
        }}
        return result;
    }
}