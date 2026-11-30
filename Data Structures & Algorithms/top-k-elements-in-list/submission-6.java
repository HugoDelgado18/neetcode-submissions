class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
        1.what information do we need to gather from nums?
        frequency of num so we know which nums appear most frequently.
        2.What data structure would you use to store that information?
        A hashMap could maintain the order for num -> frequency.
        I wonder if we could then sort the values? probably not since its a hash and we
        need to maintain the key -> value pairs.
        we need to than order the frequency values in terms of top k most frequent
        values.
        MinHeap could do this.
        We could use minheap to store the top k most frequent
        values then we could loop through frequencyTracker key equals minHeap values
        pass that into the return array?
        */
        Map<Integer, Integer> frequencyTracker = new HashMap<>();
        int[] kTopNums = new int[k];

        for (int i = 0; i < nums.length; i++) {
            frequencyTracker.put(nums[i], frequencyTracker.getOrDefault(nums[i], 0) + 1);
        }
        List<Integer> keySet = frequencyTracker.keySet().stream().sorted((a, b) ->
        Integer.compare(frequencyTracker.get(b), frequencyTracker.get(a))).toList();

        for (int i = 0; i < k; i++) {
            kTopNums[i] = keySet.get(i);
        }

        return kTopNums;
    }
}
