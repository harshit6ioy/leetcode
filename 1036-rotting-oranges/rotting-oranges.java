class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        Queue<int[]> queue=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    queue.offer(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }

        }
        int time=0;
        while(!queue.isEmpty() && fresh>0){
            int size=queue.size();
            for(int i=0;i<size;i++){
                int[] node=queue.poll();
                int r=node[0];
                int c=node[1];
                if(r!=0 && grid[r-1][c]==1){
                    grid[r-1][c]=2;
                    fresh--;
                    queue.offer(new int[]{r-1,c});
                }
                if(r!=n-1 && grid[r+1][c]==1){
                    grid[r+1][c]=2;
                    fresh--;
                    queue.offer(new int[]{r+1,c});
                }
                if(c!=0 && grid[r][c-1]==1){
                    grid[r][c-1]=2;
                    fresh--;
                    queue.offer(new int[]{r,c-1});
                }
                if(c!=m-1 && grid[r][c+1]==1){
                    grid[r][c+1]=2;
                    fresh--;
                    queue.offer(new int[]{r,c+1});
                }
            }
            time++;
        }
        return fresh==0 ? time:-1;
    }
}