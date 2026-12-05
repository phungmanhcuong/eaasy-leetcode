class Solution {
    public long maxSpending(int[][] values) {
        List<Integer> all = new ArrayList<>();
        for (int[] shop : values) {
            for (int v : shop) {
                all.add(v);
            }
        }
        Collections.sort(all); // cheapest first
        long total = 0;
        for (int day = 1; day <= all.size(); day++) {
            total += (long) all.get(day - 1) * day; // later days multiply by more
        }
        return total;
    }
}
