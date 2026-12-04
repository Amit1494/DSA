class Solution {
    public int[] topologicalSort(List<List<Integer>> graph,int[] indegree){
        Queue<Integer> q=new LinkedList<>();
        int n=indegree.length;
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        int[] result=new int[n];
        int index=0;
        while(!q.isEmpty()){
            int node=q.poll();
            result[index++]=node;
            for(int next:graph.get(node)){
                indegree[next]--;
                if(indegree[next]==0)q.offer(next);
            }
        }
        if(index!=n){
            return new int[0];
        }
        return result;
    }
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<List<Integer>> itemGraph=new ArrayList<>();
        List<List<Integer>> groupGraph=new ArrayList<>();

        for(int i=0;i<n;i++){
            if(group[i]==-1){
                group[i]=m++;
            }
        }

        for(int i=0;i<n;i++){
            itemGraph.add(new ArrayList<>());
        }
        
        for(int i=0;i<m;i++){
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree=new int[n];
        int[] groupIndegree=new int[m];
        for(int i=0;i<n;i++){
            for(int prev:beforeItems.get(i)){
            if(group[prev]==group[i]){
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;
            }
            else{
                groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
            }}
        }
        int[] sortedItems=topologicalSort(itemGraph,itemIndegree);
        int[] sortedGroups=topologicalSort(groupGraph,groupIndegree);
        if (sortedItems.length == 0 || sortedGroups.length == 0) {
            return new int[0];
        }
        List<List<Integer>> groupedItems=new ArrayList<>();
        for(int i=0;i<m;i++){
            groupedItems.add(new ArrayList<>());
        }
        for(int item:sortedItems){
            groupedItems.get(group[item]).add(item);
        }
        List<Integer> ans=new ArrayList<>();
        for(int g:sortedGroups){
            ans.addAll(groupedItems.get(g));

        }
        return ans.stream().mapToInt(Integer::intValue).toArray();

        
    }
}