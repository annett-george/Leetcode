class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int elem1 = -1, elem2= -2;
        int cnt1=0, cnt2=0;
        for(int i=0; i<nums.length; i++){
            if(cnt1==0 && elem2!=nums[i]){
                elem1=nums[i];
                cnt1++;
            }
            else if(cnt2==0 && elem1!=nums[i]){
                elem2 = nums[i];
                cnt2++;
            }
            else if(nums[i]==elem1){
                cnt1++;
            }
            else if(nums[i]==elem2){
                cnt2++;
            }
            else{
                cnt1--;
                cnt2--;
            }
        }
        cnt1=0;
        cnt2=0;
        for(int num: nums){
            if(elem1==num){
                cnt1++;
            }
            else if(elem2==num){
                cnt2++;
            }
        }
        List<Integer> res = new ArrayList<>();
        if(cnt1>nums.length/3){
            res.add(elem1);
        }
        if(cnt2>nums.length/3){
            res.add(elem2);
        }
        return res;
    }
}