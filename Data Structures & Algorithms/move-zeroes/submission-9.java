class Solution {
    public void moveZeroes(int[] nums) {
        int left = 0; int right = 1;

        if (nums.length == 1) return;

        while (left < right) {
            if (nums[left] == 0) {
                while (right < nums.length - 1 && nums[right] == 0) {
                    right++;
                }
                int lnum = nums[left];
                nums[left] = nums[right];
                nums[right] = lnum;
            }

            left++;
            if (right < nums.length - 1 && left == right) {
                right++;
            }

        }
        
    }
}