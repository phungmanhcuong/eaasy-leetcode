class Solution {
    public int createSortedArray(int[] instructions) {
        int max = 0;
        for (int x : instructions) {
            max = Math.max(max, x);
        }
        int[] tree = new int[max + 1]; // Fenwick tree: how many of each value were inserted
        long cost = 0;
        for (int i = 0; i < instructions.length; i++) {
            int x = instructions[i];
            int smaller = count(tree, x - 1);
            int larger = i - count(tree, x); // inserted so far minus those <= x
            cost += Math.min(smaller, larger); // move past whichever side is shorter
            for (int j = x; j <= max; j += j & -j) {
                tree[j]++;
            }
        }
        return (int) (cost % 1_000_000_007);
    }

    private int count(int[] tree, int x) { // how many inserted values are <= x
        int s = 0;
        for (int j = x; j > 0; j -= j & -j) {
            s += tree[j];
        }
        return s;
    }
}
