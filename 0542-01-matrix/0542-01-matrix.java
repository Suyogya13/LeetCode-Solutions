class Solution {
    public int[][] updateMatrix(int[][] mat) {
       int n=mat.length;
       int m=mat[0].length;
       int[][] dist=new int[n][m];
       for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            dist[i][j]=-1;
        }
       }
       Queue<int[]> q=new LinkedList<>();
       for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(mat[i][j]==0){
                dist[i][j]=0;
                q.add(new int[]{i,j});
            }
        }
       }
       int[] dx={-1,1,0,0};
        int[] dy={0,0,-1,1};
        while(!q.isEmpty()){
            int[] curr=q.poll();
            int x=curr[0];
            int y=curr[1];
            for (int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];
                if (nx >= 0 && nx < n &&ny >= 0 && ny < m &&dist[nx][ny] == -1) {
                    dist[nx][ny] = dist[x][y] + 1;
                    q.add(new int[]{nx, ny});
                }
            }
        }
        return dist; 
    }
}