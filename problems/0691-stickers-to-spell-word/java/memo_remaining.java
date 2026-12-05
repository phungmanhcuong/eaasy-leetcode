class Solution {
    private int[][] counts;
    private final Map<String, Integer> memo = new HashMap<>();

    public int minStickers(String[] stickers, String target) {
        counts = new int[stickers.length][26];
        for (int i = 0; i < stickers.length; i++) {
            for (char c : stickers[i].toCharArray()) {
                counts[i][c - 'a']++;
            }
        }
        char[] sorted = target.toCharArray();
        Arrays.sort(sorted); // the order of the letters is irrelevant: a canonical form improves the memo
        int res = solve(new String(sorted));
        return res >= Integer.MAX_VALUE / 2 ? -1 : res;
    }

    /** Fewest stickers for these remaining letters (a sorted string). */
    private int solve(String remaining) {
        if (remaining.isEmpty()) {
            return 0;
        }
        Integer known = memo.get(remaining);
        if (known != null) {
            return known;
        }
        int best = Integer.MAX_VALUE / 2;
        int first = remaining.charAt(0) - 'a';
        for (int[] sticker : counts) {
            if (sticker[first] == 0) {
                continue; // some sticker must supply the first letter: try only those
            }
            int[] have = sticker.clone();
            StringBuilder rest = new StringBuilder();
            for (char c : remaining.toCharArray()) {
                if (have[c - 'a'] > 0) {
                    have[c - 'a']--;
                } else {
                    rest.append(c);
                }
            }
            best = Math.min(best, 1 + solve(rest.toString()));
        }
        memo.put(remaining, best);
        return best;
    }
}
