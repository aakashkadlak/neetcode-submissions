class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         Map<String, List<String>> groups = new HashMap<>();

        for (String s : strs) {

            char[] s1 = s.toCharArray();

            Arrays.sort(s1);

            String sSorted = new String(s1);

            groups.computeIfAbsent(sSorted, k -> new ArrayList<>()).add(s);


        }

        return new ArrayList<>(groups.values());
    }
}
