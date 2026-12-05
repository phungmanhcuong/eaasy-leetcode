class Solution {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int[] greater = new int[12]; // first: how many words have f == v; then: how many have f > v
        for (String w : words) {
            greater[f(w)]++;
        }
        int above = 0;
        for (int v = 11; v >= 0; v--) { // words have at most 10 letters
            int here = greater[v];
            greater[v] = above;
            above += here;
        }
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            res[i] = greater[f(queries[i])];
        }
        return res;
    }

    /** Frequency of the smallest letter of s. */
    private int f(String s) {
        char smallest = 'z' + 1;
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c < smallest) {
                smallest = c;
                count = 1;
            } else if (c == smallest) {
                count++;
            }
        }
        return count;
    }
}
