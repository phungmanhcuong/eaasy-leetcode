class Solution {
    public int minStickers(String[] stickers, String target) {
        int t = target.length();
        int full = (1 << t) - 1;
        int[] dp = new int[1 << t]; // dp[mask]: fewest stickers that cover the target positions in mask
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int mask = 0; mask < full; mask++) { // a sticker only adds positions: masks are met in increasing order
            if (dp[mask] == Integer.MAX_VALUE) {
                continue;
            }
            for (String sticker : stickers) {
                int[] have = new int[26];
                for (char c : sticker.toCharArray()) {
                    have[c - 'a']++;
                }
                int next = mask;
                for (int i = 0; i < t; i++) { // use the sticker's letters on positions not yet covered
                    int c = target.charAt(i) - 'a';
                    if ((next >> i & 1) == 0 && have[c] > 0) {
                        have[c]--;
                        next |= 1 << i;
                    }
                }
                dp[next] = Math.min(dp[next], dp[mask] + 1);
            }
        }
        return dp[full] == Integer.MAX_VALUE ? -1 : dp[full];
    }
}
