class Solution {
    public List<List<Integer>> findPrimePairs(int n) {
        boolean[] composite = new boolean[n + 1];
        for (int i = 2; (long) i * i <= n; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= n; j += i) {
                    composite[j] = true;
                }
            }
        }
        List<List<Integer>> res = new ArrayList<>();
        for (int x = 2; x <= n / 2; x++) { // x <= y keeps each pair once
            if (!composite[x] && !composite[n - x]) {
                res.add(List.of(x, n - x));
            }
        }
        return res;
    }
}
