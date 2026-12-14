class Solution {
    public int minOperations(int[] nums, int x) {
        int sum=0;
        for(int num:nums){
            sum+=num;
        }
        int t=sum-x;
        if(t<0){
            return -1;
        }
        if(t==0){
            return nums.length;
        }
        int max=-1;
        int cs=0;
        int l=0;
        for(int r=0;r<nums.length;r++){
            cs+=nums[r];
            while(cs>t && l<=r){
                cs-=nums[l];
                l++;
            }
            if(cs==t){
                max=Math.max(max,r-l+1);
            }
        }
        if(max==-1){
            return -1;
        }
        return nums.length-max;

    }
}