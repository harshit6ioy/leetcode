class Solution {
    public int majorityElement(int[] nums) {
        int candidate=nums[0];
        int votesPolled=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==candidate){
                votesPolled+=1;
            }else{
                votesPolled-=1;
                if(votesPolled==0){
                    candidate=nums[i];
                    votesPolled=1;
                }
            }
        }
        return candidate;
    }
}