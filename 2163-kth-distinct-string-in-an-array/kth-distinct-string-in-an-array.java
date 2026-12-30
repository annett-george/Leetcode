class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hm = new HashMap<>();
        for(String str: arr){
            if(hm.containsKey(str)){
                hm.put(str,-1);
            }
            else{
                hm.put(str,0);
            }
        }
        for(String str: arr){
            if(hm.get(str)==0){
                k--;
            }
            if(k==0){
                return str;
            }
        }
        return "";
    }
}