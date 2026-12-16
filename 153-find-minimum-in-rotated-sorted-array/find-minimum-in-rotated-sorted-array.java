class Solution {
    public int findMin(int[] nums) {
        int left=0;
        int right=nums.length-1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(nums[mid]>nums[right]){
                left=mid+1;
            }else{
                if(mid-1>=0 && nums[mid]<nums[mid-1]){
                    return nums[mid];
                }
                right=mid-1;
            }
        }
        return nums[left];
    }
}