class Solution {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : arr) {
            count.merge(x, 1, Integer::sum);
        }
        List<Integer> values = new ArrayList<>(count.keySet());
        values.sort((a, b) -> Integer.compare(Math.abs(a), Math.abs(b)));
        for (int x : values) {
            int need = count.get(x); // copies of x not used as somebody's double
            if (need == 0) {
                continue;
            }
            if (x == 0) {
                if (need % 2 == 1) {
                    return false; // zeros can only pair with each other
                }
                continue;
            }
            int doubles = count.getOrDefault(2 * x, 0);
            if (doubles < need) {
                return false; // x has the smallest magnitude left: it can only be the "half" of a pair
            }
            count.put(2 * x, doubles - need);
        }
        return true;
    }
}
