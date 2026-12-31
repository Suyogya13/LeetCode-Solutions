class Solution {
    public int numSquares(int n) {
        int[] arr=new int[(int)Math.sqrt(n)];
        for(int i=0;i<arr.length;i++){
            arr[i]=(i+1)*(i+1);
        }
        int[] dp=new int[n+1];
        dp[0]=0;
        for(int i=1;i<=n;i++){
            dp[i]=Integer.MAX_VALUE;
            for(int j=0;j<arr.length;j++){
                if(arr[j]>i){
                    break;
                }
                dp[i]=Math.min(dp[i],1+dp[i-arr[j]]);
            }
        }
        return dp[n];
    }
}
