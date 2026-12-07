class Solution {
    public void moveZeroes(int[] nums) {
        // int[] nums move all zeroes to the end
        // maintain the order of non-zeroes.
        // mod original array do not create new array.
        // So we can definitely use sliding window...
        // would almost like to count zeroes and keep track of 
        // non-zeroes...
        // right moves until it finds non-zero
        // brute force will take a long time...
        // we could do some math???
        // zeroCount == nums.length break
        int nonZeroes = 0;
        int zeroCount = 0;
        int left = 0; int right = 0;


        for (int n : nums) {
            if (n == 0) {
                zeroCount++;
            }
        }

        while (left <= right) {
            if (zeroCount == nums.length) {
                break;
            }
            while (right < nums.length - 1  && nums[right] == 0) {
                right++;
            }
            zeroCount++;
            int lnum = nums[left];
            nums[left] = nums[right];
            nums[right] = lnum;
            left++;
            right = left;
            nonZeroes++;

        }
    }
}