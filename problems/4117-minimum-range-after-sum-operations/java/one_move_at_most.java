class Solution {
    public int minRange(int a, int b, int c) {
        int none = Math.max(a, Math.max(b, c)) - Math.min(a, Math.min(b, c)); // no move
        int replaceA = Math.max(b, c); // a becomes b + c: range is the larger of b and c
        int replaceB = Math.max(a, c);
        int replaceC = Math.max(a, b);
        return Math.min(none, Math.min(replaceA, Math.min(replaceB, replaceC)));
    }
}
