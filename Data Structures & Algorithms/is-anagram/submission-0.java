class Solution {
    public boolean isAnagram(String s, String t) {
 if (s.length() != t.length())
            return false;

        int[] count = new int[26]; // we know the range and its fixed, so array
        //instead of a hashmap. So, array beats hashmap here.

        for (int i = 0; i < s.length(); i++) {

            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;

        }
        
        for (int c : count) {
            if (c != 0)
                return false;
        }

            return true;
    }
}
