class Solution {
    public int flipgame(int[] fronts, int[] backs) {
        Set<Integer> blocked = new HashSet<>();
        for (int i = 0; i < fronts.length; i++) {
            if (fronts[i] == backs[i]) {
                blocked.add(fronts[i]); // this number faces up whichever way the card lies
            }
        }
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < fronts.length; i++) {
            if (!blocked.contains(fronts[i])) {
                best = Math.min(best, fronts[i]);
            }
            if (!blocked.contains(backs[i])) {
                best = Math.min(best, backs[i]);
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}
