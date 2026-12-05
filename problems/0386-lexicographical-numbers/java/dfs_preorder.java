class Solution {
    private final List<Integer> res = new ArrayList<>();
    private int n;

    public List<Integer> lexicalOrder(int n) {
        this.n = n;
        for (int first = 1; first <= 9; first++) {
            visit(first);
        }
        return res;
    }

    private void visit(long cur) {
        if (cur > n) {
            return;
        }
        res.add((int) cur); // a number comes before all numbers that extend it
        for (int digit = 0; digit <= 9; digit++) {
            visit(cur * 10 + digit);
        }
    }
}
