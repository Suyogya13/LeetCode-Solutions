class Solution {
    void dfs(int[][] image, int[][] ans, int i, int j, int color, int oldColor) {
        int n=image.length;
        int m=image[0].length;
        ans[i][j]=color;
        int[] dx={0,0,1,-1};
        int[] dy={1,-1,0,0};
        for(int k=0;k<4;k++){
            int ni=i+dx[k];
            int nj=j+dy[k];
            if(ni>=0&&ni<n&&nj>=0&&nj<m&&image[ni][nj]==oldColor&&ans[ni][nj]!= color){
                dfs(image,ans,ni,nj,color,oldColor);
            }
        }
    }
    public int[][] floodFill(int[][] image,int sr,int sc,int color){
        int n=image.length;
        int m=image[0].length;
        int[][] ans=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans[i][j]=image[i][j];
            }
        }
        int oldColor=image[sr][sc];
        if(oldColor==color){
            return ans;
        }
        dfs(image,ans,sr,sc,color,oldColor);
        return ans;
    }
}
