class Solution {
    public int countTriplets(int[] arr) {
        Map<Integer, int[]> seen = new HashMap<>(); // prefix XOR -> {how many times, sum of their indexes}
        seen.put(0, new int[] {1, 0}); // the empty prefix, at index 0
        int prefix = 0;
        int total = 0;
        for (int k = 0; k < arr.length; k++) {
            prefix ^= arr[k];
            int[] s = seen.computeIfAbsent(prefix, x -> new int[2]);
            // each earlier equal prefix at index i gives a zero-XOR block arr[i..k] and k - i choices of j
            total += s[0] * k - s[1];
            s[0]++;
            s[1] += k + 1; // this prefix ends just before index k + 1
        }
        return total;
    }
}
