class Solution {
    private final List<Integer> masks = new ArrayList<>();

    public int maxLength(List<String> arr) {
        for (String w : arr) {
            int mask = 0;
            boolean distinct = true;
            for (char c : w.toCharArray()) {
                int bit = 1 << (c - 'a');
                if ((mask & bit) != 0) {
                    distinct = false; // a word with a repeated letter can never be used
                    break;
                }
                mask |= bit;
            }
            if (distinct) {
                masks.add(mask);
            }
        }
        return search(0, 0);
    }

    /** Longest length reachable from word index i when the letters in `used` are taken. */
    private int search(int i, int used) {
        if (i == masks.size()) {
            return Integer.bitCount(used);
        }
        int best = search(i + 1, used); // skip word i
        if ((used & masks.get(i)) == 0) {
            best = Math.max(best, search(i + 1, used | masks.get(i))); // take it if it shares no letter
        }
        return best;
    }
}
