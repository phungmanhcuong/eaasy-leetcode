class Solution {
    public long maximumPoints(int[] enemyEnergies, int currentEnergy) {
        long min = Long.MAX_VALUE;
        long sum = 0;
        for (int e : enemyEnergies) {
            min = Math.min(min, e);
            sum += e;
        }
        if (currentEnergy < min) {
            return 0; // cannot even get the first point
        }
        // absorb every enemy except the weakest one, then keep beating the weakest one
        return (currentEnergy + sum - min) / min;
    }
}
