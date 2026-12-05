class Solution {
    public int[] decode(int[] encoded) {
        int n = encoded.length + 1; // n is odd
        int all = 0;
        for (int v = 1; v <= n; v++) {
            all ^= v; // XOR of the whole permutation
        }
        int restXor = 0; // XOR of perm[1..n-1]: encoded[1] = perm[1]^perm[2], encoded[3] = perm[3]^perm[4], ...
        for (int i = 1; i < encoded.length; i += 2) {
            restXor ^= encoded[i];
        }
        int[] perm = new int[n];
        perm[0] = all ^ restXor;
        for (int i = 0; i < encoded.length; i++) {
            perm[i + 1] = perm[i] ^ encoded[i];
        }
        return perm;
    }
}
