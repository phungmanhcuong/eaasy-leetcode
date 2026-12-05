class Solution {
    public int minSwaps(String s) {
        int open = 0; // '[' still waiting for a ']'
        int unmatched = 0; // ']' with nothing to close
        for (char c : s.toCharArray()) {
            if (c == '[') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                unmatched++;
            }
        }
        return (unmatched + 1) / 2; // one swap fixes two unmatched ']'
    }
}
