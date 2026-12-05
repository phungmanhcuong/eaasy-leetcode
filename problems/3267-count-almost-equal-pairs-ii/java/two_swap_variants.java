class Solution {
    public int countPairs(int[] nums) {
        int width = 0;
        for (int x : nums) {
            width = Math.max(width, String.valueOf(x).length());
        }
        Map<String, Integer> seen = new HashMap<>(); // earlier numbers, padded with leading zeros
        int pairs = 0;
        for (int x : nums) {
            char[] d = String.format("%0" + width + "d", x).toCharArray();
            Set<String> variants = new HashSet<>();
            variants.add(new String(d));
            for (int i = 0; i < width; i++) {
                for (int j = i + 1; j < width; j++) {
                    swap(d, i, j);
                    variants.add(new String(d)); // one swap
                    for (int p = 0; p < width; p++) {
                        for (int q = p + 1; q < width; q++) {
                            swap(d, p, q);
                            variants.add(new String(d)); // two swaps
                            swap(d, p, q);
                        }
                    }
                    swap(d, i, j);
                }
            }
            for (String v : variants) {
                pairs += seen.getOrDefault(v, 0);
            }
            seen.merge(new String(d), 1, Integer::sum);
        }
        return pairs;
    }

    private void swap(char[] d, int i, int j) {
        char t = d[i];
        d[i] = d[j];
        d[j] = t;
    }
}
