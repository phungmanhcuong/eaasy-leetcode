class Solution {
    public int numFactoredBinaryTrees(int[] arr) {
        final int mod = 1_000_000_007;
        int[] a = arr.clone();
        Arrays.sort(a); // children are smaller than their parent: process in increasing order
        Map<Integer, Long> trees = new HashMap<>(); // value -> number of trees with that root
        long total = 0;
        for (int i = 0; i < a.length; i++) {
            long count = 1; // the single node
            for (int j = 0; j < i; j++) {
                if (a[i] % a[j] == 0) {
                    Long right = trees.get(a[i] / a[j]);
                    if (right != null) {
                        count = (count + trees.get(a[j]) * right) % mod; // left child a[j], right child the cofactor
                    }
                }
            }
            trees.put(a[i], count);
            total = (total + count) % mod;
        }
        return (int) total;
    }
}
