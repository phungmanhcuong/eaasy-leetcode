class Solution {
    public int minimumChairs(String s) {
        int inside = 0;
        int most = 0;
        for (char c : s.toCharArray()) {
            inside += c == 'E' ? 1 : -1;
            most = Math.max(most, inside); // the busiest moment
        }
        return most;
    }
}
