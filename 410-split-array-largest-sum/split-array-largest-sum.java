class Solution {
    public int splitArray(int[] nums, int k) {
        if(nums.length<k){
            return -1;
        }
        int low = nums[0], high=0;
        for(int num: nums){
            if(num>low){
                low=num;
            }
            high+=num;
        }
        int res=-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(count(nums,mid)<=k){
                res=mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return res;
    }
    public int count(int[] nums , int x){
        int cnt =0;
        int sum=0;
        for(int num: nums){
            if(sum+num<=x){
                sum+=num;
            }
            else{
                cnt++;
                sum=num;
            }
        }
        return cnt+1;
    }
}