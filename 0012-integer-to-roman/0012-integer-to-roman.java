class Solution {
    public String intToRoman(int num) {
        int[] value={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] symbol={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        HashMap<Integer,String> map=new HashMap<>();
        for(int i=0;i<value.length;i++){
            map.put(value[i],symbol[i]);
        }
        String ans="";
        for(int i=0;i<value.length;i++){
            while(num>=value[i]){
                ans+=map.get(value[i]);
                num-=value[i];
            }
        }
        return ans;
    }
}
