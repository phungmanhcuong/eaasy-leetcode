class Solution {
    public long wonderfulSubstrings(String word) {
        long[] seen = new long[1024]; // how many prefixes had each parity mask
        seen[0] = 1; // the empty prefix
        int mask = 0;
        long count = 0;
        for (char c : word.toCharArray()) {
            mask ^= 1 << (c - 'a'); // flip this letter's parity
            count += seen[mask]; // every letter even in between
            for (int b = 0; b < 10; b++) {
                count += seen[mask ^ (1 << b)]; // exactly one letter odd
            }
            seen[mask]++;
        }
        return count;
    }
}
