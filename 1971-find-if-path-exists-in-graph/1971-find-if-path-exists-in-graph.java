class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination) return true;
        List<List<Integer>> adj=new ArrayList<>();
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            List<Integer> list=new ArrayList<>();
            adj.add(list);
        }
        for(int j=0;j<edges.length;j++){
            int a=edges[j][0];
            int b=edges[j][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        return bfs(source,destination,vis,adj);

    }
    private boolean bfs(int start,int end,boolean[] vis,List<List<Integer>> adj){
        
        Queue<Integer> q=new LinkedList<>();
        q.add(start);
        vis[start]=true;
        while(q.size()>0){
            int front=q.remove();
            if(front == end) return true;
            for(int ele:adj.get(front)){
                if(!vis[ele]){
                    q.add(ele);
                    vis[ele]=true;
                }
            }
        }
        return false;
    }
}