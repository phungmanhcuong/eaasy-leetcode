class Solution {
    private static final long MOD = 1_000_000_007;
    private long[][] choose;

    public int numOfWays(int[] nums) {
        int n = nums.length;
        choose = new long[n + 1][n + 1]; // Pascal's triangle: choose[a][b] = C(a, b) mod p
        for (int a = 0; a <= n; a++) {
            choose[a][0] = 1;
            for (int b = 1; b <= a; b++) {
                choose[a][b] = (choose[a - 1][b - 1] + choose[a - 1][b]) % MOD;
            }
        }
        List<Integer> all = new ArrayList<>();
        for (int x : nums) {
            all.add(x);
        }
        return (int) ((ways(all) - 1 + MOD) % MOD); // leave out the original order itself
    }

    /** Orders of `list` that build the same BST (the first element is the root). */
    private long ways(List<Integer> list) {
        if (list.size() <= 2) {
            return 1;
        }
        int root = list.get(0);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for (int i = 1; i < list.size(); i++) {
            (list.get(i) < root ? left : right).add(list.get(i)); // keeps each side's own order
        }
        long mix = choose[list.size() - 1][left.size()]; // where the left numbers go among the others
        return mix * ways(left) % MOD * ways(right) % MOD;
    }
}
