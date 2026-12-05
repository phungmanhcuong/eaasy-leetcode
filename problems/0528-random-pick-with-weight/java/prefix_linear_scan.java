class Solution {
    private final int[] weights;
    private int total = 0;
    private final Random random = new Random();

    public Solution(int[] w) {
        weights = w;
        for (int x : w) {
            total += x;
        }
    }

    public int pickIndex() {
        int target = random.nextInt(total); // 0 .. total - 1
        for (int i = 0; i < weights.length; i++) {
            if (target < weights[i]) {
                return i; // the ticket falls into this index's block
            }
            target -= weights[i];
        }
        return weights.length - 1; // not reached
    }
}
