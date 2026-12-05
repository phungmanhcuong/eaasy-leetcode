class Solution {
    public int[][] substringXorQueries(String s, int[][] queries) {
        Map<Integer, int[]> first = new HashMap<>(); // value -> its shortest, leftmost substring
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '0') {
                first.putIfAbsent(0, new int[] {i, i}); // "0" is the only way to write 0 without extra zeros
                continue;
            }
            int value = 0;
            for (int j = i; j < n && j < i + 30; j++) { // values fit in 30 bits
                value = value * 2 + (s.charAt(j) - '0');
                first.putIfAbsent(value, new int[] {i, j});
            }
        }
        int[][] res = new int[queries.length][];
        for (int q = 0; q < queries.length; q++) {
            int[] hit = first.get(queries[q][0] ^ queries[q][1]); // val ^ first = second means val = first ^ second
            res[q] = hit == null ? new int[] {-1, -1} : hit;
        }
        return res;
    }
}
