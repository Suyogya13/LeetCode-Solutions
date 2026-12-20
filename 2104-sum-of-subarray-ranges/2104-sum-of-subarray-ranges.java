class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        int p1=0;
        int p2=0;
        int min=0;
        int max=0;
        long sum=0;
        while(p1<n){
            if(p2==p1){
                min=nums[p2];
                max=nums[p2];
            }
            else{
                if(nums[p2]<min){
                    min=nums[p2];
                }
                if(nums[p2]>max){
                    max=nums[p2];
                }
            }
            sum+=(max-min);
            p2++;
            if(p2==n){
                p1++;
                p2=p1;
            }
        }
        return sum;
    }
}
