class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        if(nums.length>threshold){
            return -1;
        }
        int res=-1;
        int low=1,high=1;
        for(int num: nums){
            if(num>high){
                high=num;
            }
        }
        while(low<=high){
            int mid = low +(high-low)/2;
            long sum=0;
            for(int num: nums){
                sum+=((long)num+mid-1)/mid;
            }
            if(sum<=threshold){
                res=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return res;
    }
}