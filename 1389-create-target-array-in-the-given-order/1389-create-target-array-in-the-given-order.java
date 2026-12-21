class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            int val=nums[i];
            for(int j=i;j>index[i];j--){
                nums[j]=nums[j-1];
            }
            nums[index[i]]=val;
        }
       return nums;
    }
}