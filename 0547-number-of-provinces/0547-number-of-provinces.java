class Solution {
    public int findCircleNum(int[][] isConnected) {
        int count=0;
        int n=isConnected.length;
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                bfs(isConnected, i, vis);
                //dfs(isConnected, i, vis);
                count++;
            }
        }
        return count;
    }
    private void dfs(int isConnected[][],int i,boolean[] vis ){
        vis[i]=true;
        for(int j=0;j<isConnected.length;j++){
            if(isConnected[i][j]==1 && !vis[j]){
                dfs(isConnected,j,vis);
            }
        }
    }
    private void bfs(int isCon[][],int i,boolean[] vis){
        int n=isCon.length;
        vis[i]=true;
        Queue<Integer> q=new LinkedList<>();
        q.add(i);
        while(q.size()>0){
            int front=q.remove();
            for(int j=0;j<n;j++){
                if(isCon[front][j]==1 && !vis[j]){
                    q.add(j);
                    vis[j]=true;
                }
            }
        }
    }
}