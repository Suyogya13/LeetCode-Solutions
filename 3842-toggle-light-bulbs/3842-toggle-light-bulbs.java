class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
        HashMap<Integer, Integer> m= new HashMap<>();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(m.containsKey(bulbs.get(i))){
                m.put(bulbs.get(i),m.get(bulbs.get(i))+1);
            } 
            else{
                m.put(bulbs.get(i), 1);
            }
        }
        for(int key:m.keySet()){
            if(m.get(key)%2!=0){
                ans.add(key);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}