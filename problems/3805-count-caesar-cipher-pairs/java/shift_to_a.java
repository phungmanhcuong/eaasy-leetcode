class Solution {
    public long countPairs(String[] words) {
        Map<String, Long> count = new HashMap<>();
        long pairs = 0;
        for (String w : words) {
            int shift = w.charAt(0) - 'a';
            char[] c = new char[w.length()];
            for (int i = 0; i < c.length; i++) {
                c[i] = (char) ('a' + (w.charAt(i) - 'a' - shift + 26) % 26); // first letter becomes 'a'
            }
            String key = new String(c);
            long before = count.getOrDefault(key, 0L);
            pairs += before; // pairs with every earlier word of the same form
            count.put(key, before + 1);
        }
        return pairs;
    }
}
