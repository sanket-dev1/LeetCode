class Solution {
    static boolean var;
  void bfs(int i,int[][] arr,int[] vis){
    vis[i]=0;
    Queue<Integer> q=new LinkedList<>();
    q.add(i);
    while (q.size()>0) {
      int front=q.remove();
      int color=vis[front];
      for(int ele:arr[front]){
        if(vis[ele]==vis[front]){
          var=false;
          return;
        }
        if(vis[ele]==-1){
          q.add(ele);
          vis[ele]=1-color;
        }
      }
    }
  }
    public boolean isBipartite(int[][] arr){
      var=true;
      int n=arr.length;
      int vis[]=new int[n];
      Arrays.fill(vis,-1);
      for(int i=0;i<n;i++){
        if(var==false) return false;
        if(vis[i]==-1){
          bfs(i,arr,vis);
        }
    }
    return var;
  }
}