class Solution {
    public String mergeCharacters(String s, int k) {
        StringBuilder t = new StringBuilder(s);
        boolean merged = true;
        while (merged) {
            merged = false;
            search:
            for (int i = 0; i < t.length(); i++) { // smallest left index first
                for (int j = i + 1; j < t.length() && j - i <= k; j++) { // then smallest right index
                    if (t.charAt(i) == t.charAt(j)) {
                        t.deleteCharAt(j); // the right one merges into the left
                        merged = true;
                        break search;
                    }
                }
            }
        }
        return t.toString();
    }
}
