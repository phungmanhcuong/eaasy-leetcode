class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int best = 0;
        for (int i = 0; i < arrays.size(); i++) {
            for (int j = 0; j < arrays.size(); j++) {
                if (i != j) {
                    List<Integer> a = arrays.get(i);
                    List<Integer> b = arrays.get(j);
                    best = Math.max(best, b.get(b.size() - 1) - a.get(0)); // largest of b minus smallest of a
                }
            }
        }
        return best;
    }
}
