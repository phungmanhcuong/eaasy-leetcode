class Solution {
    public int countKeyChanges(String s) {
        String t = s.toLowerCase(); // Shift does not count as a different key
        int changes = 0;
        for (int i = 1; i < t.length(); i++) {
            if (t.charAt(i) != t.charAt(i - 1)) {
                changes++;
            }
        }
        return changes;
    }
}
