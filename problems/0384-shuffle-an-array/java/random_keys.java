class Solution {
    private final int[] original;
    private final Random random = new Random();

    public Solution(int[] nums) {
        original = nums.clone();
    }

    public int[] reset() {
        return original.clone();
    }

    public int[] shuffle() {
        int n = original.length;
        double[] key = new double[n];
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            key[i] = random.nextDouble(); // an independent random key per element
            order[i] = i;
        }
        Arrays.sort(order, (x, y) -> Double.compare(key[x], key[y])); // the order of the keys is a random order
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = original[order[i]];
        }
        return a;
    }
}
