class Solution {
    public int dfs(int row,int col,int[][] grid){
        int n=grid.length;
        int m=grid[0].length;
        if(row<0 || row>=n || col<0 || col>=m || grid[row][col]!=1){
            return 0;
        }
        grid[row][col]=0;
        int area=1;
        area+=dfs(row+1,col,grid);
        area+=dfs(row-1,col,grid);
        area+=dfs(row,col+1,grid);
        area+=dfs(row,col-1,grid);
        return area;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int maxarea=0;
        int area=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    area=dfs(i,j,grid);
                    maxarea=Math.max(maxarea,area);
                }
            }
        }
        return maxarea;

    }
}