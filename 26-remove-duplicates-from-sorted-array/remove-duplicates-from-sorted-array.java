class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length>1){
            int left=0;
            int right=1;
            while(right<nums.length){
                if(nums[right]!=nums[left]){
                    left++;
                    nums[left]=nums[right];
                }
                right++;
            }
            return left+1;
        }
        return 1;
    }
}