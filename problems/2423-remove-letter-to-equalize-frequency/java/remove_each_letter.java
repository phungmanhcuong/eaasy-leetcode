class Solution {
    public boolean equalFrequency(String word) {
        int[] count = new int[26];
        for (char c : word.toCharArray()) {
            count[c - 'a']++;
        }
        for (int c = 0; c < 26; c++) {
            if (count[c] == 0) {
                continue;
            }
            count[c]--; // try removing one copy of this letter
            int target = 0;
            boolean equal = true;
            for (int x : count) {
                if (x == 0) {
                    continue; // a letter that is gone does not count
                }
                if (target == 0) {
                    target = x;
                } else if (x != target) {
                    equal = false;
                }
            }
            count[c]++;
            if (equal) {
                return true;
            }
        }
        return false;
    }
}
