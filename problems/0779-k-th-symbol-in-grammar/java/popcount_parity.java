class Solution {
    public int kthGrammar(int n, int k) {
        return Integer.bitCount(k - 1) & 1; // one flip for every "right child" step on the path from the root
    }
}
