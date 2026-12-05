class Solution {
    public int countRotations(String s, int k) {
        int n = s.length();
        int count = 0;
        for (int r = 0; r < n; r++) { // the rotation starts at index r
            int score = 0;
            for (int i = 0; i + 1 < n; i++) {
                if (s.charAt((r + i) % n) == s.charAt((r + i + 1) % n)) {
                    score++;
                }
            }
            if (score == k) {
                count++;
            }
        }
        return count;
    }
}
