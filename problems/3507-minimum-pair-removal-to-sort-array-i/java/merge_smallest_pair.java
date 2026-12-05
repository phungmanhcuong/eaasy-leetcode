class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Integer> a = new ArrayList<>();
        for (int x : nums) {
            a.add(x);
        }
        int ops = 0;
        while (!sorted(a)) {
            int best = 0;
            for (int i = 1; i + 1 < a.size(); i++) {
                if (a.get(i) + a.get(i + 1) < a.get(best) + a.get(best + 1)) {
                    best = i; // strictly smaller keeps the leftmost on ties
                }
            }
            a.set(best, a.get(best) + a.get(best + 1));
            a.remove(best + 1);
            ops++;
        }
        return ops;
    }

    private boolean sorted(List<Integer> a) {
        for (int i = 0; i + 1 < a.size(); i++) {
            if (a.get(i) > a.get(i + 1)) {
                return false;
            }
        }
        return true;
    }
}
