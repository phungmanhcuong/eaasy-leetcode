class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int[] prefix = new int[arr.length + 1]; // prefix[i]: XOR of arr[0 .. i-1]
        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] ^ arr[i];
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            // the shared part before `left` cancels out, because x ^ x = 0
            res[q] = prefix[queries[q][1] + 1] ^ prefix[queries[q][0]];
        }
        return res;
    }
}
