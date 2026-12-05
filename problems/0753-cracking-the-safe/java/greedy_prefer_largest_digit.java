class Solution {
    public String crackSafe(int n, int k) {
        int total = 1;
        for (int i = 0; i < n; i++) {
            total *= k;
        }
        StringBuilder sb = new StringBuilder("0".repeat(n));
        Set<String> seen = new HashSet<>();
        seen.add(sb.toString());
        for (int count = 1; count < total; count++) {
            String tail = sb.substring(sb.length() - (n - 1)); // the last n - 1 digits typed
            for (int d = k - 1; d >= 0; d--) { // prefer the largest digit: 0 is kept for last
                if (seen.add(tail + d)) {
                    sb.append(d);
                    break;
                }
            }
        }
        return sb.toString();
    }
}
