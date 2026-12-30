class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> l=new ArrayList<>();
        List<Integer> temp= new ArrayList<>();
        fun(k,n,1,0,temp,l);
        return l;
    }
    void fun(int k,int n,int i,int sum,List<Integer> temp,List<List<Integer>> l){
        if(sum==n && k==0){
            l.add(new ArrayList<>(temp));
            return;
        }
        if(i>9 || sum>n || k<0){
            return;
        }
        temp.add(i);
        fun(k-1,n,i+1,sum+i,temp,l);
        temp.remove(temp.size()-1);
        fun(k,n,i+1,sum,temp,l);
    }
}