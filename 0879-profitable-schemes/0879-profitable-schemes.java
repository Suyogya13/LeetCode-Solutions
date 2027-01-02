class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        int m=group.length;
        int mod=1000000007;
        int[][][] dp=new int[m+1][n+1][minProfit+1];
        dp[0][0][0]=1;
        for(int i=1;i<=m;i++){
            for(int j=0;j<=n;j++){
                for(int k=0;k<=minProfit;k++){
                    dp[i][j][k]=(dp[i][j][k]+dp[i-1][j][k])%mod;
                    if(j+group[i-1]<=n){
                        int tempG=j+group[i-1];
                        int tempP=Math.min(minProfit,k+profit[i-1]);
                        dp[i][tempG][tempP]=(dp[i][tempG][tempP]+dp[i-1][j][k])%
                        mod;
                    }
                }
            }
        }
        int ans=0;
        for(int j=0;j<=n;j++){
            ans=(ans+dp[m][j][minProfit])%mod;
        }
        return ans;
    }
}