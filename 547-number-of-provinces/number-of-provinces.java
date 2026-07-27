class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[] visited=new boolean[n];
        int provinces=0;
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i,visited,isConnected);
                provinces++;
            }
        }
        return provinces;
    }
    public static void dfs(int node,boolean[] visited,int[][] graph){
        visited[node]=true;
        for(int j=0;j<graph.length;j++){
            if(graph[node][j]==1 && !visited[j]){
                dfs(j,visited,graph);
            }
        }
    }
}