class Solution {
    public String pushDominoes(String dominoes) {
        int n = dominoes.length();
        int[] force = new int[n];
        int f = 0; // strength of the push to the right arriving here: n at an R, one less per step
        for (int i = 0; i < n; i++) {
            char c = dominoes.charAt(i);
            f = c == 'R' ? n : c == 'L' ? 0 : Math.max(f - 1, 0);
            force[i] += f;
        }
        f = 0;
        for (int i = n - 1; i >= 0; i--) {
            char c = dominoes.charAt(i);
            f = c == 'L' ? n : c == 'R' ? 0 : Math.max(f - 1, 0);
            force[i] -= f; // pushes to the left count negatively
        }
        StringBuilder sb = new StringBuilder();
        for (int x : force) {
            sb.append(x > 0 ? 'R' : x < 0 ? 'L' : '.');
        }
        return sb.toString();
    }
}
