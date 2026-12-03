class Solution {
    public boolean isInterleave(String s1,String s2,String s3){
        if(s1.length()+s2.length()!=s3.length()){
            return false;
        }
        Boolean[][] dp=new Boolean[s1.length()+1][s2.length()+1];
        return solve(s1,s2,s3,0,0,0,dp);
    }
    boolean solve(String s1,String s2,String s3,int i,int j,int k,Boolean[][] dp){
        if(i==s1.length()&&j==s2.length()){
            return true;
        }
        if(dp[i][j]!=null){
            return dp[i][j];
        }
        if(i==s1.length()){
            if(s2.charAt(j)==s3.charAt(k)){
                return dp[i][j]=solve(s1,s2,s3,i,j+1,k+1,dp);
            } 
            else{
                return dp[i][j]=false;
            }
        }
        else if(j==s2.length()){
            if(s1.charAt(i)==s3.charAt(k)){
                return dp[i][j]=solve(s1,s2,s3,i+1,j,k+1,dp);
            } 
            else{
                return dp[i][j]=false;
            }
        }
        else{
            if(s1.charAt(i)==s3.charAt(k)){
                if(solve(s1,s2,s3,i+1,j,k+1,dp)){
                    return dp[i][j]=true;
                }
            }
            if(s2.charAt(j)==s3.charAt(k)){
                if(solve(s1,s2,s3,i,j+1,k+1,dp)){
                    return dp[i][j]=true;
                }
            }
        }
        return dp[i][j]=false;
    }
}