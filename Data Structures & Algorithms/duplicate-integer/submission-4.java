class Solution {
    public boolean hasDuplicate(int[] nums) {
        /*
            Okay so get a nums array
            we want how often something shows up.
            so set or map..we want a map for frequency tracking
            we could use a set for hasSeen?
            oh misunderstood this is hasSeen not frequency
            return false default..
            limits...can be side zero with no repeats so if size is 1 or zero no repeats
        */
        if (nums.length <= 1) return false;

        Set<Integer> hasSeen = new HashSet<>();

        for (int num : nums) {
            boolean seen = hasSeen.contains(num);
            if (seen) {
                return true;
            } else {
                hasSeen.add(num);
            }
        }


        return false;
    }
}