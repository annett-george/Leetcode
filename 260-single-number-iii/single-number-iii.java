class Solution {
    public int[] singleNumber(int[] nums) {
        int[] arr = new int[nums.length];
        int k=0;
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int num: nums){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }
        for(int key: hm.keySet()){
            if(hm.get(key)%2!=0){
                arr[k++]=key;
            }
        }
        arr = Arrays.copyOfRange(arr,0,k);
        return arr;
    }
}