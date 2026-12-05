class Solution {
    public long beautifulSubstrings(String s, int k) {
        int m = 1;
        while ((long) m * m % k != 0) {
            m++; // the vowel count must be a multiple of m
        }
        int period = 2 * m; // so the length must be a multiple of 2m
        Map<Long, Integer> seen = new HashMap<>(); // (balance, index mod 2m) -> how many prefixes
        int balance = 0; // vowels minus consonants so far
        seen.put(key(0, 0), 1); // the empty prefix
        long count = 0;
        for (int i = 0; i < s.length(); i++) {
            balance += "aeiou".indexOf(s.charAt(i)) >= 0 ? 1 : -1;
            long key = key(balance, (i + 1) % period);
            count += seen.getOrDefault(key, 0); // same balance and a length that is a multiple of 2m
            seen.merge(key, 1, Integer::sum);
        }
        return count;
    }

    private long key(int balance, int pos) {
        return (long) balance * 4096 + pos; // pos < 2m <= 2000
    }
}
