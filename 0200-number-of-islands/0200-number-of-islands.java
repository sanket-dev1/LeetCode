class Solution {
    class pair{
        int row,col;
        pair(int row,int col){
            this.row=row;
            this.col=col;
        }
    }
    public int numIslands(char[][] grid) {
        int count=0;
        int row=grid.length;
        int col=grid[0].length;
        boolean[][] vis=new boolean[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(vis[i][j]==false && grid[i][j]=='1'){
                    bfs(i,j,vis,grid);
                    count++;
                }
            }
        }
        return count;
    }
    void bfs(int i,int j,boolean vis[][],char grid[][]){
        vis[i][j]=true;
        int m=grid.length;
        int n=grid[0].length;
        Queue<pair> q=new LinkedList<>();
        q.add(new pair(i,j));
        while(q.size()>0){
            pair front=q.remove();
            int row=front.row,col=front.col;
            if(row>0){
                if(vis[row-1][col]==false && grid[row-1][col]=='1'){
                    q.add(new pair(row-1,col));
                    vis[row-1][col]=true;
                }
            }
            if(row+1<m){
                if(vis[row+1][col]==false && grid[row+1][col]=='1'){
                    q.add(new pair(row+1,col));
                    vis[row+1][col]=true;
                }
            }
            if(col>0){
                if(vis[row][col-1]==false && grid[row][col-1]=='1'){
                    q.add(new pair(row,col-1));
                    vis[row][col-1]=true;
                }
            }
            if(col+1<n){
                if(vis[row][col+1]==false && grid[row][col+1]=='1'){
                    q.add(new pair(row,col+1));
                    vis[row][col+1]=true;
                }
            }
        }
    }

}