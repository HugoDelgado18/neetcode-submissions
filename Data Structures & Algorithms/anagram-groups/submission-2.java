class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> hash = new HashMap<>();    

        for (String s : strs) {
            char[] charArr = s.toCharArray();
            Arrays.sort(charArr);
            String sortedStr = new String(charArr);
            // System.out.println(sortedStr);         
            hash.computeIfAbsent(sortedStr, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(hash.values());
    }
}
