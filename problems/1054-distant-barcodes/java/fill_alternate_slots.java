class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int b : barcodes) {
            count.merge(b, 1, Integer::sum);
        }
        List<Integer> values = new ArrayList<>(count.keySet());
        values.sort((a, b) -> count.get(b) - count.get(a)); // most frequent first
        int n = barcodes.length;
        int[] res = new int[n];
        int slot = 0; // 0, 2, 4, ... and then 1, 3, 5, ...
        for (int value : values) {
            for (int k = count.get(value); k > 0; k--) {
                res[slot] = value;
                slot += 2;
                if (slot >= n) {
                    slot = 1;
                }
            }
        }
        return res;
    }
}
