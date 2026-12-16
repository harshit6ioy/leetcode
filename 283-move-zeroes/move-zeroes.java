class Solution {
    public void moveZeroes(int[] nums) {
        if(nums.length > 1) {
            int left = 0;
            int right = 1;

            while(right < nums.length) {
                if(nums[left] == 0) {
                    int temp = nums[left];
                    nums[left] = nums[right];
                    nums[right] = temp;
                    right++;
                } else {
                    left++;
                    if(left==right){
                        right++;
                    }
                }
            }
        }
    }
}