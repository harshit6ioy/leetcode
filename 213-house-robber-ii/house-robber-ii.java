class Solution {
    public int maxi(int[] nums,int start,int end){
        int[] dp=new int[end-start+1];
        int n=dp.length;
        dp[0]=nums[start];
        if(n==1){
            return dp[0];
        }
        dp[1]=Math.max(nums[start+1],nums[start]);
        for(int i=2;i<n;i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+nums[start+i]);
        }
        return dp[n-1];
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int skipfirst=maxi(nums,1,n-1);
        int skiplast=maxi(nums,0,n-2);
        return skipfirst>=skiplast ? skipfirst:skiplast;
    }
}