class Solution {
    public boolean isPalindrome(String s) {
        String revS = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0; int right = revS.length() - 1;
        System.out.println(revS);
        while (left <= right) {
            if (revS.charAt(left) != revS.charAt(right)) {
                System.out.println(revS.charAt(left));
                System.out.println(revS.charAt(right));
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
