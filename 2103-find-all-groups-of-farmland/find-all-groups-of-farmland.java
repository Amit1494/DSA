class Solution {
    ArrayList<int[]> result=new ArrayList<>();
    public int[][] findFarmland(int[][] land) {
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1){
                    int r1=i;
                    int c1=j;
                    int[] coordintes={r1,c1,r1,c1};
                    dfs(land,i,j,coordintes);
                    result.add(coordintes);

                }
            }
        }
        return result.toArray(new int[result.size()][]);

    }
    public void dfs(int[][] grid,int i,int j,int[] coordinates){
        int m=grid.length;
        int n=grid[0].length;
        if(i<0 ||i>=m||j<0||j>=n){
            return  ;
        }
        if(grid[i][j]==0){
            return ;
        }
        grid[i][j]=0;
        
        coordinates[2] = Math.max(coordinates[2], i);
        coordinates[3] = Math.max(coordinates[3], j);
        
        dfs(grid,i+1,j,coordinates);
        dfs(grid,i-1,j,coordinates);
        dfs(grid,i,j+1,coordinates);
        dfs(grid,i,j-1,coordinates);
        
    }
}