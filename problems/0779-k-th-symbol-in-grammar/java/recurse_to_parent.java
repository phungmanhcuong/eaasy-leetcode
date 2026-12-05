class Solution {
    public int kthGrammar(int n, int k) {
        if (n == 1) {
            return 0;
        }
        int parent = kthGrammar(n - 1, (k + 1) / 2);
        // 0 -> 01 and 1 -> 10: the left child (odd k) copies the parent, the right child (even k) flips it
        return k % 2 == 1 ? parent : 1 - parent;
    }
}
