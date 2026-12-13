class Solution {
    public int maxScore(int[] nums, int k) {
        int sum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        if(n==k){
            return sum;
        }   
        int l=0;
        int w=n-k;
        int wins=0;
        int min=Integer.MAX_VALUE;
        for(int r=0;r<n;r++){
            wins+=nums[r];
            if(r-l+1==w){
                min=Math.min(wins,min);
                wins-=nums[l];
                l++;
            }
        }
        return sum-min;
    }
}