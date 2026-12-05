class Solution {
    public int longestWPI(int[] hours) {
        Map<Integer, Integer> first = new HashMap<>(); // prefix score -> first day index where it occurs
        int score = 0; // tiring days minus non-tiring days so far
        int best = 0;
        for (int i = 0; i < hours.length; i++) {
            score += hours[i] > 8 ? 1 : -1;
            if (score > 0) {
                best = i + 1; // the whole prefix is well-performing
            } else {
                Integer start = first.get(score - 1); // the earliest prefix that is lower by one
                if (start != null) {
                    best = Math.max(best, i - start);
                }
            }
            first.putIfAbsent(score, i);
        }
        return best;
    }
}
