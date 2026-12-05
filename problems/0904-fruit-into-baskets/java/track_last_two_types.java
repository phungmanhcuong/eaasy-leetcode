class Solution {
    public int totalFruit(int[] fruits) {
        int best = 0;
        int current = 0; // length of the window that ends here and holds at most two types
        int last = -1; // the type of the most recent tree
        int secondLast = -1; // the other type in the window
        int lastRun = 0; // length of the trailing run of `last`
        for (int f : fruits) {
            if (f == last || f == secondLast) {
                current++;
            } else {
                current = lastRun + 1; // keep only the trailing run of the previous type, plus this tree
            }
            if (f == last) {
                lastRun++;
            } else {
                lastRun = 1;
                secondLast = last;
                last = f;
            }
            best = Math.max(best, current);
        }
        return best;
    }
}
