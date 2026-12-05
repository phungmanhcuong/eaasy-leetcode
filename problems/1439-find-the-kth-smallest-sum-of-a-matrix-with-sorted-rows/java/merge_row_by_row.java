class Solution {
    public int kthSmallest(int[][] mat, int k) {
        List<Integer> sums = new ArrayList<>();
        sums.add(0);
        for (int[] row : mat) {
            List<Integer> next = new ArrayList<>();
            for (int s : sums) {
                for (int x : row) {
                    next.add(s + x); // every way to extend a kept sum with this row
                }
            }
            Collections.sort(next);
            sums = new ArrayList<>(next.subList(0, Math.min(k, next.size()))); // only the k smallest can matter
        }
        return sums.get(k - 1);
    }
}
