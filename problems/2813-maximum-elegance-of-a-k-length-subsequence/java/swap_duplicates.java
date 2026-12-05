class Solution {
    public long findMaximumElegance(int[][] items, int k) {
        int[][] a = items.clone();
        Arrays.sort(a, (x, y) -> y[0] - x[0]); // most profit first
        Set<Integer> cats = new HashSet<>();
        Deque<Integer> repeats = new ArrayDeque<>(); // profits of chosen items whose category was already there
        long profit = 0;
        for (int i = 0; i < k; i++) {
            profit += a[i][0];
            if (!cats.add(a[i][1])) {
                repeats.push(a[i][0]); // the top of the stack is the cheapest repeat
            }
        }
        long best = profit + (long) cats.size() * cats.size();
        for (int i = k; i < a.length && !repeats.isEmpty(); i++) {
            if (cats.add(a[i][1])) { // a new category: trade the cheapest repeat for it
                profit += a[i][0] - repeats.pop();
                best = Math.max(best, profit + (long) cats.size() * cats.size());
            }
        }
        return best;
    }
}
