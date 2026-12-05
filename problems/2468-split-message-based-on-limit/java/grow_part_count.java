class Solution {
    public String[] splitMessage(String message, int limit) {
        int n = message.length();
        int digitsSoFar = 0; // total digits of 1..k
        for (int k = 1; k <= n; k++) {
            digitsSoFar += String.valueOf(k).length();
            int kLen = String.valueOf(k).length();
            if (3 + 2 * kLen >= limit) {
                break; // even "<k/k>" leaves no room for a letter
            }
            long room = (long) k * (limit - 3 - kLen) - digitsSoFar; // letters k parts can carry
            if (room >= n) {
                String[] parts = new String[k];
                int idx = 0;
                for (int a = 1; a <= k; a++) {
                    String tag = "<" + a + "/" + k + ">";
                    int take = Math.min(n - idx, limit - tag.length());
                    parts[a - 1] = message.substring(idx, idx + take) + tag;
                    idx += take;
                }
                return parts;
            }
        }
        return new String[0];
    }
}
