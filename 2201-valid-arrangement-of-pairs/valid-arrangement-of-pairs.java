class Solution {
    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer,ArrayList<Integer>> adj=new HashMap<>();
        HashMap<Integer,Integer> indegree=new HashMap<>();
        HashMap<Integer,Integer> outdegree=new HashMap<>();
        for(int []edge:pairs){
            int u=edge[0];
            int v=edge[1];
            adj.computeIfAbsent(u,k->new ArrayList<>()).add(v);
            outdegree.put(u,outdegree.getOrDefault(u,0)+1);
            indegree.put(v,indegree.getOrDefault(v,0)+1);

        }
        int start=pairs[0][0];
        for(int i:outdegree.keySet()){
            if(outdegree.getOrDefault(i,0)-indegree.getOrDefault(i,0)==1){
                start=i;
                break;
            }
        }
        Stack<Integer> stack=new Stack<>();
        ArrayList<Integer> result=new ArrayList<>();
        stack.push(start);
        while(!stack.isEmpty()){
            int node=stack.peek();
            if(adj.containsKey(node) && !adj.get(node).isEmpty()){
                int next=adj.get(node).remove(adj.get(node).size()-1);
                stack.push(next);
            }
            else {
                result.add(stack.pop());
            }
        }
        Collections.reverse(result);
        int res[][]=new int[pairs.length][2];
        for(int i=0;i<result.size()-1;i++){
            res[i][0]=result.get(i);
            res[i][1]=result.get(i+1);
        }
        return res;
        

    }
}