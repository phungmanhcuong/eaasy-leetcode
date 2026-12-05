class Solution {
    public int minOperations(String s) {
        int smallest = 26; // the smallest letter that is not 'a' (26: none)
        for (char c : s.toCharArray()) {
            if (c != 'a') {
                smallest = Math.min(smallest, c - 'a');
            }
        }
        return smallest == 26 ? 0 : 26 - smallest; // steps around to 'a'
    }
}
