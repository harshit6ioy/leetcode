class Solution {
    public void dfs(int node,ArrayList<ArrayList<Integer>> graph,boolean[] visited){
        visited[node]=true;
        for(int neighbor:graph.get(node)){
            if(!visited[neighbor]){
                dfs(neighbor,graph,visited);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
       ArrayList<ArrayList<Integer>> graph=new ArrayList<>();
       int n=isConnected.length;
       for(int i=0;i<n;i++){
        graph.add(new ArrayList<>());
       } 
       for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(isConnected[i][j]==1 && i!=j){
                graph.get(i).add(j);
            }
        }
        
       }
       boolean[] visited=new boolean[n];
       int provinces=0;
       for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(i,graph,visited);
                provinces+=1;
            }
       }
       return provinces;
    }
}