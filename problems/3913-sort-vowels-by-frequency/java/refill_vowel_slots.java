class Solution {
    public String sortVowels(String s) {
        String vowels = "aeiou";
        int[] count = new int[5];
        int[] first = new int[5];
        Arrays.fill(first, Integer.MAX_VALUE);
        for (int i = 0; i < s.length(); i++) {
            int v = vowels.indexOf(s.charAt(i));
            if (v >= 0) {
                count[v]++;
                first[v] = Math.min(first[v], i);
            }
        }
        Integer[] order = {0, 1, 2, 3, 4};
        Arrays.sort(order, (a, b) -> count[a] != count[b] ? count[b] - count[a] : first[a] - first[b]);
        StringBuilder fill = new StringBuilder(); // the vowels in their new order
        for (int v : order) {
            for (int t = 0; t < count[v]; t++) {
                fill.append(vowels.charAt(v));
            }
        }
        char[] res = s.toCharArray();
        int next = 0;
        for (int i = 0; i < res.length; i++) {
            if (vowels.indexOf(res[i]) >= 0) {
                res[i] = fill.charAt(next++); // only vowel positions change
            }
        }
        return new String(res);
    }
}
