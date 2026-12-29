class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        fun(candidates,0,0,target,temp,l);
        return l;
    }
    void fun(int[] arr,int i,int sum,int target,List<Integer> temp,List<List<Integer>>l){
        if(i>=arr.length||sum>target){
            return;
        }
        if(sum==target){
            l.add(new ArrayList<>(temp));
            return;
        }
        temp.add(arr[i]);
        fun(arr,i,sum+arr[i],target,temp,l);
        temp.remove(temp.size()-1);
        fun(arr,i+1,sum,target,temp,l);
        return;
    }
}