class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        boolean[] used = new boolean[baskets.length];
        int unplaced = 0;
        for (int f : fruits) {
            boolean placed = false;
            for (int j = 0; j < baskets.length && !placed; j++) {
                if (!used[j] && baskets[j] >= f) { // the first free basket that is big enough
                    used[j] = true;
                    placed = true;
                }
            }
            if (!placed) {
                unplaced++;
            }
        }
        return unplaced;
    }
}
