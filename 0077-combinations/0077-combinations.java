class Solution {
    public List<List<Integer>> combine(int n, int k) {
       List<List<Integer>> l=new ArrayList<>();
        List<Integer> temp= new ArrayList<>();
        fun(k,n,1,temp,l);
        return l;
    }
    void fun(int k,int n,int i,List<Integer> temp,List<List<Integer>> l){
        if(k==0){
            l.add(new ArrayList<>(temp));
            return;
        }
        if(i>n || k<0){
            return;
        }
        temp.add(i);
        fun(k-1,n,i+1,temp,l);
        temp.remove(temp.size()-1);
        fun(k,n,i+1,temp,l); 
    }
}