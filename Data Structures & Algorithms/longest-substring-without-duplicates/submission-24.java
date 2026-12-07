class Solution {
    public int lengthOfLongestSubstring(String s) {
        /*
            String s, find the length of the longestSubString
            WITHOUT duplicate chars
            Okay so sliding window..
            Use Set?
            have a counter
            should we start at left then move on?
            return 0 if empty string
            if we go through the string with repeats than its 1;
            should we clear?
        */
        Set<Character> seen = new HashSet<>();
        int max = 0;
        int left = 0; int right = 0;

        if (s.length() <= 1) return s.length();
        while (left <= right) {
            if (right <= s.length() - 1 && !seen.contains(s.charAt(right))) {
                seen.add(s.charAt(right));
                right++;
            } else {
                max = Math.max(max, seen.size());
                seen.remove(s.charAt(left));
                left++;
                if (left > s.length() - 1) break;
            }
        }

        return max;
    }
}
