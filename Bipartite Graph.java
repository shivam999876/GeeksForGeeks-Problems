class Solution {
 private boolean bfs( int node,ArrayList<ArrayList<Integer>>adj,int[]vis){
     Queue<Integer>q=new ArrayDeque<>();
     q.offer(node);
     vis[node]=0;
     while(!q.isEmpty()){
         int cur=q.poll();
         for(int it:adj.get(cur)){
            if(vis[it]==-1){
            vis[it]=1-vis[cur];
            q.offer(it);
         }else if(vis[it]==vis[cur]) return false;
         }
 }
 return true;
 }
 public boolean isBipartite(ArrayList<ArrayList<Integer>>adj) {
    int V=adj.size();
    int[]vis=new int[V];
    Arrays.fill(vis,-1);
    for(int i=0;i<V;i++){
        if(vis[i]==-1)
        if(bfs(i,adj,vis)==false) return false;
    }
    return true;
    }
}
