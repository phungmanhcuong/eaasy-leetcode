class Solution {
    public List<List<Integer>> reconstructMatrix(int upper, int lower, int[] colsum) {
        int n = colsum.length;
        Integer[] top = new Integer[n];
        Integer[] bottom = new Integer[n];
        for (int i = 0; i < n; i++) {
            top[i] = 0;
            bottom[i] = 0;
            if (colsum[i] == 2) { // forced: a 1 in both rows
                top[i] = 1;
                bottom[i] = 1;
                upper--;
                lower--;
            }
        }
        for (int i = 0; i < n; i++) {
            if (colsum[i] == 1) {
                if (upper >= lower) { // give it to the row that still needs more
                    top[i] = 1;
                    upper--;
                } else {
                    bottom[i] = 1;
                    lower--;
                }
            }
        }
        if (upper != 0 || lower != 0) {
            return new ArrayList<>(); // the row sums cannot be met
        }
        List<List<Integer>> res = new ArrayList<>();
        res.add(Arrays.asList(top));
        res.add(Arrays.asList(bottom));
        return res;
    }
}
