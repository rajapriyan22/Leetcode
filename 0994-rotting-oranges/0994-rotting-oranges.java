class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
       Queue<int[]> q = new ArrayDeque<>();
       int[][] vis=new int[m][n];
       for(int i=0;i<vis.length;i++){
       Arrays.fill(vis[i],0);
       }
        for(int i=0;i<m;i++){
             for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    count++;
                }if(grid[i][j]==2){
               q.offer(new int[]{i,j});
               vis[i][j]=1;

                }
             }
        }
        if(count==0){
            return 0;
        }
        int time=0;
        int[] drow={-1,0,1,0};
        int[] dcol={0,1,0,-1};
        while(!q.isEmpty()){
            int s=q.size();
           
            for(int k=0;k<s;k++){
              int []curr=q.poll();
            int i=curr[0];
            int j=curr[1];
            
            for(int d=0;d<drow.length;d++){
                int r=i+drow[d];
                int c=j+dcol[d];
                if(r>=0&&r<m&&c>=0&&c<n&&vis[r][c]==0&&grid[r][c]==1){
                     q.offer(new int[]{r,c});
                      vis[r][c]=1;
                      count--;

                }
      
            }
            }
            time++;
        }
        return count==0?time-1:-1;
    }
}