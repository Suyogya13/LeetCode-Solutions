class Solution {
    public int deleteAndEarn(int[] nums) {
        int max=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int[] arr=new int[max+1];
        for(int i=0;i<nums.length;i++){
            arr[nums[i]]+=nums[i];
        }
        int[] dp=new int[max+1];
        for(int i=0;i<=max;i++){
            dp[i]=-1;
        }
        return solve(arr,max,dp);
    }
    int solve(int[] arr,int i,int[] dp){
        if(i<=0){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int take=arr[i]+solve(arr,i-2,dp);
        int notTake=solve(arr,i-1,dp);
        return dp[i]=Math.max(take,notTake);
    }
}