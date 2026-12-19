class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean vis[]=new boolean[n];
        vis[0]=true;
        Queue<Integer> q=new LinkedList<>();
        q.add(0);
        
        while(q.size()>0){
            int front=q.remove();
            for(int ele:rooms.get(front)){
                if(!vis[ele]){
                    q.add(ele);
                    vis[ele]=true;
                }
            }
        }
        for(boolean ele:vis){
            if(ele==false) return false;
        }
        return true;
    }
}