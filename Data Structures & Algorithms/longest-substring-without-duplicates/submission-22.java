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
        // int count = 0;
        int left = 0; int right = 0;

        if (s.length() <= 1) return s.length();
        // System.out.println("length: " + s.length());
        while (left <= right) {
            // System.out.println("max: " + max);
            // System.out.println("seen: " + seen);

            if (right <= s.length() - 1 && !seen.contains(s.charAt(right))) {
                seen.add(s.charAt(right));
                // count++;
                right++;
                // System.out.println("right " + right);
                // System.out.println("s.length() " + s.length());
            } else {
                // System.out.println("left " + left);
                max = Math.max(max, seen.size());
                seen.remove(s.charAt(left));
                

                left++;
                if (left > s.length() - 1) break;
                // System.out.println("left: " + left + "length: " + s.length());
                // count = 0;

            }

        }
        // System.out.println(max);
        // System.out.println(seen);

        return max;
    }
}
