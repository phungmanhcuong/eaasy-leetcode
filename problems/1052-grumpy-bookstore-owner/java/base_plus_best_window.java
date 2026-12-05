class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int base = 0; // satisfied without using the technique
        int gain = 0; // customers recovered inside the current window
        int bestGain = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) {
                base += customers[i];
            } else {
                gain += customers[i]; // enters the window
            }
            if (i >= minutes && grumpy[i - minutes] == 1) {
                gain -= customers[i - minutes]; // leaves the window
            }
            bestGain = Math.max(bestGain, gain);
        }
        return base + bestGain;
    }
}
