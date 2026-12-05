class Solution {
    public int maximumScore(int a, int b, int c) {
        int total = a + b + c;
        int largest = Math.max(a, Math.max(b, c));
        // every turn uses 2 stones; and every turn uses at least one stone outside the largest pile
        return Math.min(total / 2, total - largest);
    }
}
