class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<List<Integer>>> graph=new ArrayList<>();
        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++){
            List<Integer> pair=new ArrayList<>();
            int u=times[i][0];
            int v=times[i][1];
            int t=times[i][2];
            pair.add(v);
            pair.add(t);
            graph.get(u).add(pair);
        }
        int[] dist=new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[k]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        pq.offer(new int[]{0,k});
        while(!pq.isEmpty()){
            int[] node=pq.poll();
            int x=node[0];
            int y=node[1];
            for(List<Integer> neighbor:graph.get(y)){
                int a=dist[neighbor.get(0)];
                int b=neighbor.get(1);
                if(x+b<a){
                    dist[neighbor.get(0)]=x+b;
                    pq.offer(new int[]{dist[neighbor.get(0)],neighbor.get(0)});
                }
            }
        }
        int max=0;
        for(int i=1;i<n+1;i++){
            if(dist[i]==Integer.MAX_VALUE){
                return -1;
            }
            max=Math.max(dist[i],max);

        }
        return max;
    }
}