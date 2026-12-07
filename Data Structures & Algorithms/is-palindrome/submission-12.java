class Solution {
    public boolean isPalindrome(String s) {
        String revS = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0; int right = revS.length() - 1;
        while (left <= right) {
            if (revS.charAt(left) != revS.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
