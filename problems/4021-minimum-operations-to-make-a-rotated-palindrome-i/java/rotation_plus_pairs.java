class Solution {
    public int minOperations(String s) {
        int n = s.length();
        int best = Integer.MAX_VALUE;
        for (int r = 0; r < n; r++) { // r left rotations: the string starts at index r
            int cost = r;
            for (int i = 0; i < n / 2; i++) {
                int a = s.charAt((r + i) % n) - 'a';
                int b = s.charAt((r + n - 1 - i) % n) - 'a';
                int up = ((b - a) % 26 + 26) % 26; // raise a until it becomes b
                cost += Math.min(up, (26 - up) % 26); // or raise b until it becomes a
            }
            best = Math.min(best, cost);
        }
        return best;
    }
}
